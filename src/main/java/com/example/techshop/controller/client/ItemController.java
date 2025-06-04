package com.example.techshop.controller.client;

import com.example.techshop.domain.*;
import com.example.techshop.domain.request.PaymentRequest;
import com.example.techshop.repository.*;
import com.example.techshop.service.*;
import com.example.techshop.service.specification.ProductSpec;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import vn.payos.PayOS;
import vn.payos.type.CheckoutResponseData;
import vn.payos.type.ItemData;
import vn.payos.type.PaymentData;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
@Slf4j(topic = "Item-Controller")
public class ItemController {

    private final UserService userService;

    @Value("${NGROK_URL}")
    private String NGROK_URL;

    private final PayOS payOS;

    @Value("${PAYOS_CLIENT_ID}")
    private String clientId;

    @Value("${PAYOS_API_KEY}")
    private String apiKey;

    @Value("${PAYOS_CHECKSUM_KEY}")
    private String checksumKey;

    private final ProductService productService;
    private final CategoryService categoryService;
    private final ReviewService reviewService;
    private final ProductRepository productRepository;
    private final OrderDetailRepository orderDetailRepository;
    private final BrandService brandService;
    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final CartDetailRepository cartDetailRepository;

    @GetMapping("product/{productId}")
    public String showProductDetail(@PathVariable("productId") long productId, Model model) {
        Product product = productService.getProductById(productId);
        if (product == null) {
            return "redirect:/";
        }

        List<Review> reviews = reviewService.findByProductId(productId);
        model.addAttribute("product", product);
        model.addAttribute("reviews", reviews);

        return "client/product/detail";
    }

    @PostMapping("/add-product-to-cart/{id}")
    public String addProductToCart(@PathVariable long id, HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        String email = (String) session.getAttribute("email");
        long productId = id;

        productService.handleAddProductToCart(email, productId, session, 1);
        return "redirect:/";
    }

    @PostMapping("/add-product-from-view-detail")
    public String handleAddProductFromViewDetail(
            HttpServletRequest request,
            @RequestParam("id") long id,
            @RequestParam("quantity") long quantity) {
        HttpSession session = request.getSession(false);
        String email = (String) session.getAttribute("email");
        productService.handleAddProductToCart(email, id, session, quantity);
        return "redirect:/product/" + id;
    }

    @GetMapping("/cart")
    public String getCartTable(Model model, HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        User user = new User();

        long id = (long) session.getAttribute("id");
        user.setId(id);
        Cart cart = productService.getCartByUser(user);

        List<CartDetail> cartDetails = cart == null ? new ArrayList<>() : cart.getCartDetails();
        double totalPrice = 0;
        for (CartDetail cd : cartDetails) {
            totalPrice += cd.getPrice() * cd.getQuantity();
        }
        model.addAttribute("cartDetails", cartDetails);
        model.addAttribute("totalPrice", totalPrice);
        model.addAttribute("cart", cart);
        return "client/cart/show";
    }

    @PostMapping("/delete-cart-product/{id}")
    public String deleteCartDetail(@PathVariable Long id, HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        long cartDetailId = id;
        productService.deleteACartDetail(cartDetailId, session);
        return "redirect:/cart";
    }

    @GetMapping("/checkout")
    public String getCheckOutPage(Model model, HttpServletRequest request) {
        User currentUser = new User();
        HttpSession session = request.getSession(false);
        long id = (long) session.getAttribute("id");
        currentUser.setId(id);

        Cart cart = productService.getCartByUser(currentUser);
        List<CartDetail> cartDetails = cart == null ? new ArrayList<CartDetail>() : cart.getCartDetails();

        double totalPrice = 0;
        for (CartDetail cd : cartDetails) {
            totalPrice += cd.getPrice() * cd.getQuantity();
        }

        model.addAttribute("cartDetails", cartDetails);
        model.addAttribute("totalPrice", totalPrice);
        model.addAttribute("cart", cart);

        return "client/cart/checkout";
    }

    @PostMapping("/confirm-checkout")
    public String getCheckoutPage(@ModelAttribute("cart") Cart cart, HttpSession session) {
        // Kiểm tra giỏ hàng
        List<CartDetail> cartDetails = cart == null ? new ArrayList<>() : cart.getCartDetails();

        // Cập nhật giỏ hàng (kiểm tra tồn kho, giá, v.v.)
        productService.handleUpdateCartBeforeCheckout(cartDetails);

        // Lưu giỏ hàng vào session để sử dụng trong /place-order
        session.setAttribute("cart", cart);

        return "redirect:/checkout";
    }

    @PostMapping("/place-order")
    public String handlePlaceOrder(
            HttpServletRequest request,
            @RequestParam("receiverName") String receiverName,
            @RequestParam("receiverAddress") String receiverAddress,
            @RequestParam("receiverPhone") String receiverPhone,
            @RequestParam("paymentMethod") String paymentMethod) {
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        User currentUser = (User) session.getAttribute("user");
        if (currentUser == null) {
            return "redirect:/login";
        }

        Cart cart = cartRepository.findByUser(currentUser);
        List<CartDetail> cartDetails = cart == null ? new ArrayList<>() : cart.getCartDetails();
        if (cartDetails.isEmpty()) {
            return "redirect:/cart";
        }

        try {
            // 1. Tạo danh sách ItemData và tính tổng amount
            List<ItemData> items = new ArrayList<>();
            double amount = 0.0;

            for (CartDetail cartDetail : cartDetails) {
                Product product = productRepository.findById(cartDetail.getProduct().getId())
                        .orElseThrow(() -> new Exception("Product not found"));

                if (product.getQuantity() < cartDetail.getQuantity()) {
                    throw new IllegalStateException("Insufficient stock for product: " + product.getName());
                }

                int priceInCents = (int) (product.getPrice() * 100);
                ItemData item = ItemData.builder()
                        .name(product.getName())
                        .price(priceInCents / 100)
                        .quantity((int) cartDetail.getQuantity())
                        .build();
                items.add(item);
                amount += product.getPrice() * cartDetail.getQuantity();
            }

            Long tempOrderCode = System.currentTimeMillis();

            Map<String, Object> tempOrderData = new HashMap<>();
            tempOrderData.put("tempOrderCode", tempOrderCode);
            tempOrderData.put("user", currentUser);
            tempOrderData.put("amount", amount);
            tempOrderData.put("receiverName", receiverName);
            tempOrderData.put("receiverAddress", receiverAddress);
            tempOrderData.put("receiverPhone", receiverPhone);
            session.setAttribute("tempOrder_" + tempOrderCode, tempOrderData);

            if ("QR".equals(paymentMethod)) {
                String description = "Order" + tempOrderCode.toString().substring(0, 6);
                PaymentData paymentData = PaymentData.builder()
                        .orderCode(tempOrderCode)
                        .description(description)
                        .amount((int) amount)
                        .items(items)
                        .returnUrl(NGROK_URL + "thanks")
                        .cancelUrl(NGROK_URL + "payment-cancel")
                        .build();

                CheckoutResponseData data = payOS.createPaymentLink(paymentData);

                return "redirect:" + data.getCheckoutUrl();
            } else {
                log.info("Processing COD order for user: {}", currentUser.getEmail());
                Order order = new Order();
                order.setUser(currentUser);
                order.setTotalPrice(amount);
                order.setReceiverName(receiverName);
                order.setReceiverAddress(receiverAddress);
                order.setReceiverPhone(receiverPhone);
                order.setStatus("Đang chờ xử lý(Chưa thanh toán)");
                order.setPaymentMethod("COD");
                order.setOrderDate(LocalDateTime.now());
                log.info("Saving Order: {}", order);
                orderRepository.save(order);
                log.info("Saved Order: {}", order);

                for (CartDetail cartDetail : cartDetails) {
                    Product product = productRepository.findById(cartDetail.getProduct().getId()).orElse(null);
                    if (product != null) {
                        log.info("Processing CartDetail: productId={}, quantity={}", product.getId(), cartDetail.getQuantity());
                        OrderDetail orderDetail = new OrderDetail();
                        orderDetail.setOrder(order);
                        orderDetail.setProduct(cartDetail.getProduct());
                        orderDetail.setQuantity(cartDetail.getQuantity());
                        orderDetail.setPrice(product.getPrice());
                        log.info("Saving OrderDetail: {}", orderDetail);
                        orderDetailRepository.save(orderDetail);

                        product.setQuantity(product.getQuantity() - cartDetail.getQuantity());
                        product.setSold(product.getSold() + cartDetail.getQuantity());
                        log.info("Saving Product: {}", product);
                        productRepository.save(product);
                    }
                    cartDetailRepository.delete(cartDetail);
                }

                session.setAttribute("sum", 0);
                session.removeAttribute("cart");

                return "redirect:/thanks";
            }
        } catch (Exception e) {
            log.error("Error in /place-order: ", e);
            return "redirect:/checkout";
        }
    }

    @PostMapping(path = "/confirm-webhook")
    @ResponseBody
    @Transactional
    public ResponseEntity<ObjectNode> confirmWebhook(@RequestBody Map<String, String> requestBody, HttpSession session) {
        ObjectMapper objectMapper = new ObjectMapper();
        ObjectNode response = objectMapper.createObjectNode();

        try {
            log.info("Webhook request body: {}", requestBody);

            // Parse và kiểm tra các tham số
            Long orderId = Long.parseLong(requestBody.get("orderId"));
            String status = requestBody.get("status");
            Double webhookAmount = Double.parseDouble(requestBody.get("amount")) / 100.0;

            // Kiểm tra đơn hàng
            Order order = orderRepository.findById(orderId).orElse(null);
            if (order == null) {
                log.error("Order not found: {}", orderId);
                return badRequest(response, "Order not found in database");
            }

            // Kiểm tra số tiền
            if (Math.abs(order.getTotalPrice() - webhookAmount) > 0.01) {
                log.error("Amount mismatch for order {}: expected {}, received {}", orderId, order.getTotalPrice(), webhookAmount);
                return badRequest(response, "Amount mismatch");
            }

            // Xử lý trạng thái thanh toán
            if ("Thanh toán thành công".equalsIgnoreCase(status) || "SUCCESS".equalsIgnoreCase(status)) {
                order.setOrderDate(LocalDateTime.now());
                order.setStatus("Đang chờ xử lý(đã thanh toán)");

                // Cập nhật số lượng sản phẩm
                for (OrderDetail orderDetail : order.getOrderDetails()) {
                    Product product = orderDetail.getProduct();
                    if (product.getQuantity() < orderDetail.getQuantity()) {
                        log.error("Insufficient quantity for product {} in order {}", product.getId(), orderId);
                        return badRequest(response, "Insufficient product quantity");
                    }
                    product.setQuantity(product.getQuantity() - orderDetail.getQuantity());
                    product.setSold(product.getSold() + orderDetail.getQuantity());
                    productRepository.save(product);
                }

                orderRepository.save(order);
                log.info("Order {} updated to status: {}", orderId, order.getStatus());

                // Xóa giỏ hàng và dữ liệu tạm
                Cart cart = (Cart) session.getAttribute("cart");
                if (cart != null) {
                    cartRepository.delete(cart);
                    session.removeAttribute("cart");
                }
                session.removeAttribute("tempOrder_" + orderId);

                return successResponse(response, objectMapper, "Order updated: " + orderId);
            } else {
                orderRepository.delete(order);
                session.removeAttribute("tempOrder_" + orderId);
                log.info("Order {} deleted due to status: {}", orderId, status);
                return badRequest(response, "Payment not successful, order deleted");
            }
        } catch (Exception e) {
            log.error("Error processing webhook: {}", e.getMessage(), e);
            return errorResponse(response, "Error processing webhook: " + e.getMessage());
        }
    }

    // Helper methods để trả về response
    private ResponseEntity<ObjectNode> badRequest(ObjectNode response, String message) {
        response.put("error", -1);
        response.put("message", message);
        return ResponseEntity.badRequest().body(response);
    }

    private ResponseEntity<ObjectNode> successResponse(ObjectNode response, ObjectMapper objectMapper, String data) {
        response.put("error", 0);
        response.put("message", "Order updated successfully");
        response.set("data", objectMapper.valueToTree(data));
        return ResponseEntity.ok(response);
    }

    private ResponseEntity<ObjectNode> errorResponse(ObjectNode response, String message) {
        response.put("error", -1);
        response.put("message", message);
        response.set("data", null);
        return ResponseEntity.status(500).body(response);
    }

    @GetMapping("/payment-cancel")
    public String handlePaymentCancel(@RequestParam("orderCode") String orderCodeStr, HttpSession session) {
        try {
            Long orderCode = null;
            if (orderCodeStr != null && !orderCodeStr.isEmpty()) {
                try {
                    orderCode = Long.valueOf(orderCodeStr);
                } catch (NumberFormatException e) {
                    log.warn("Invalid orderCode format: {}", orderCodeStr);
                }
            }

            if (orderCode == null) {
                log.warn("orderCode is null in /payment-cancel");
                return "redirect:/checkout";
            }

            String tempOrderKey = "tempOrder_" + orderCode;
            if (session.getAttribute(tempOrderKey) != null) {
                session.removeAttribute(tempOrderKey);
                log.info("Removed temp order key: {}", tempOrderKey);
            } else {
                log.warn("No tempOrder found for orderCode: {}", orderCode);
            }

            session.removeAttribute("tempOrder_" + orderCode);
            return "redirect:/checkout";
        } catch (Exception e) {
            log.error("Error in /payment-cancel: ", e);
            return "redirect:/checkout";
        }
    }

    @GetMapping("/error")
    public String handlePaymentError(
            @RequestParam(value = "orderCode", required = false) String orderCodeStr,
            @RequestParam(value = "status", required = false) String status,
            @RequestParam(value = "cancel", required = false) String cancelStr,
            HttpSession session) {
        log.info("Received request to /error with orderCode: {}, status: {}, cancel: {}", orderCodeStr, status, cancelStr);
        try {
            Long orderCode = null;
            if (orderCodeStr != null && !orderCodeStr.isEmpty()) {
                try {
                    orderCode = Long.valueOf(orderCodeStr);
                } catch (NumberFormatException e) {
                    log.warn("Invalid orderCode format: {}", orderCodeStr);
                }
            }

            boolean isCancel = "true".equalsIgnoreCase(cancelStr);

            if (orderCode == null) {
                log.warn("orderCode is null or invalid");
            }
            if (!"CANCELLED".equalsIgnoreCase(status)) {
                log.warn("status is not CANCELLED: {}", status);
            }
            if (!isCancel) {
                log.warn("cancel is not true: {}", cancelStr);
            }

            if (orderCode == null && status == null && cancelStr == null) {
                log.warn("All parameters are null, possibly not a PayOS callback");
                return "redirect:/checkout";
            }

            if (orderCode == null || !"CANCELLED".equalsIgnoreCase(status) || !isCancel) {
                log.warn("Invalid or unexpected request to /error: orderCode={}, status={}, cancel={}", orderCodeStr, status, cancelStr);
                return "redirect:/checkout";
            }

            String tempOrderKey = "tempOrder_" + orderCode;
            if (session.getAttribute(tempOrderKey) != null) {
                session.removeAttribute(tempOrderKey);
                log.info("Removed temp order for orderCode: {}", orderCode);
            } else {
                log.warn("No tempOrder found for orderCode: {}", orderCode);
            }

            return "redirect:/checkout";
        } catch (Exception e) {
            log.error("Error in /error: ", e);
            return "redirect:/checkout";
        }
    }

    @GetMapping("/thanks")
    public String getThanksPage(Model model) {
        return "client/cart/thanks";
    }

    @GetMapping("/products")
    public String getProductsPage(
            Model model,
            @RequestParam(value = "category", required = false) List<String> categoryName,
            @RequestParam(value = "brand", required = false) List<String> brandName,
            @RequestParam(value = "sort", required = false) String sort,
            @RequestParam("page") Optional<String> optionalPage,
            HttpServletRequest request) {
        List<Category> categories = categoryService.findAll();
        List<Brand> brands = brandService.findAll();

        // Parse page parameter
        int page = 1;
        try {
            if (optionalPage.isPresent()) {
                page = Integer.parseInt(optionalPage.get());
            }
        } catch (Exception e) {
            // Default to page 1 on error
        }

        Sort sortOrder = Sort.unsorted();
        if ("asc".equalsIgnoreCase(sort)) {
            sortOrder = Sort.by("price").ascending();
        } else if ("desc".equalsIgnoreCase(sort)) {
            sortOrder = Sort.by("price").descending();
        }

        // Create pageable with 2 items per page
        Pageable pageable = PageRequest.of(page - 1, 8, sortOrder);

        // Build specification based on filters
        Specification<Product> spec = Specification.where(null);
        if (categoryName != null && !categoryName.isEmpty()) {
            spec = spec.and(ProductSpec.hasCategories(categoryName));
        }
        if (brandName != null && !brandName.isEmpty()) {
            spec = spec.and(ProductSpec.hasBrands(brandName));
        }

        // Fetch products with specification
        Page<Product> product = productRepository.findAll(spec, pageable);
        List<Product> products = product.getContent();

        // Build query string for pagination links
        StringBuilder queryBuilder = new StringBuilder();
        if (categoryName != null && !categoryName.isEmpty()) {
            for (String category : categoryName) {
                queryBuilder.append("&category=").append(category);
            }
        }
        if (brandName != null && !brandName.isEmpty()) {
            for (String brand : brandName) {
                queryBuilder.append("&brand=").append(brand);
            }
        }
        if (sort != null && !sort.isEmpty()) {
            queryBuilder.append("&sort=").append(sort);
        }
        String queryString = queryBuilder.toString();

        // Add attributes to the model
        model.addAttribute("categories", categories);
        model.addAttribute("products", products);
        model.addAttribute("brands", brands);
        model.addAttribute("sort", sort);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", product.getTotalPages());
        model.addAttribute("queryString", queryString);

        return "client/product/show";
    }
}
