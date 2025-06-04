package com.example.techshop.service;

import com.example.techshop.domain.*;
import com.example.techshop.repository.*;
import com.example.techshop.service.specification.ProductSpec;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    private final CartRepository cartRepository;

    private final CartDetailRepository cartDetailRepository;

    private final UserService userService;

    private final OrderRepository orderRepository;

    private final OrderDetailRepository orderDetailRepository;

    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();
        productRepository.findAll().forEach(products::add);
        return products;
    }

    public Product getProductById(long id) {
        Optional<Product> Product = productRepository.findById(id);
        return Product.orElse(null);
    }

    public Product saveProduct(Product Product) {
        Product.setSold(0L);
        return productRepository.save(Product);
    }

    public void deleteProduct(long id) {
        productRepository.deleteById(id);
    }

    public void handleAddProductToCart(String email, long productId, HttpSession session, long quantity) {

        User user = userService.getUSerByEmail(email);
        // Check has user had cart? Not yet -> create new one
        if (user != null) {
            Cart cart = cartRepository.findByUser(user);
            if (cart == null) {
                Cart newCart = new Cart();
                newCart.setUser(user);
                newCart.setSum(0);

                cart = cartRepository.save(newCart);
            }

            // find product
            Optional<Product> productOptional = productRepository.findById(productId);
            if (productOptional.isPresent()) {
                Product realProduct = productOptional.get();
                // Check has product existed in cart?
                CartDetail oldDetail = cartDetailRepository.findByCartAndProduct(cart, realProduct);

                if (oldDetail == null) {
                    // Save cart detail
                    CartDetail cartDetail = new CartDetail();
                    cartDetail.setCart(cart);
                    cartDetail.setProduct(realProduct);
                    cartDetail.setPrice(realProduct.getPrice());
                    cartDetail.setQuantity(quantity);
                    cartDetailRepository.save(cartDetail);

                    int sumCart = cart.getSum() + 1;
                    cart.setSum(sumCart);

                    cartRepository.save(cart);
                    session.setAttribute("sum", sumCart);
                } else {
                    oldDetail.setQuantity(oldDetail.getQuantity() + quantity);
                    cartDetailRepository.save(oldDetail);
                }

            }

        }

    }

    public Cart getCartByUser(User user) {
        return cartRepository.findByUser(user);
    }

    public void deleteACartDetail(long id, HttpSession session) {
        Optional<CartDetail> cartDetailOptional = cartDetailRepository.findById(id);
        if (cartDetailOptional.isPresent()) {
            CartDetail cartDetail = cartDetailOptional.get();

            Cart cart = cartDetail.getCart();
            // delete cartDetail
            cartDetailRepository.deleteById(id);

            int cartSum = cart.getSum();
            if (cartSum > 1) {
                cart.setSum(cartSum - 1);
                session.setAttribute("sum", cart.getSum());
                cartRepository.save(cart);
            } else {
                cartRepository.deleteById(cart.getId());
                session.setAttribute("sum", 0);

            }

        }
    }

    // Hàm xử lý cập nhật lại trường Quantity của product trong cartDetail
    // Vì số lượng sản phẩm trong cartDetail có thể đã thay đổi từ view của người
    // dùng
    // Cụ thể là thay đổi Quantity khi nhấn nút Tăng hoặc Giảm từ file
    // client/cart/show.jsp
    public void handleUpdateCartBeforeCheckout(List<CartDetail> cartDetails) {
        for (CartDetail cartDetail : cartDetails) {
            Optional<CartDetail> cdOptional = cartDetailRepository.findById(cartDetail.getId());
            if (cdOptional.isPresent()) {
                CartDetail currentDetail = cdOptional.get();
                currentDetail.setQuantity(cartDetail.getQuantity());
                cartDetailRepository.save(currentDetail);
            }
        }
    }

    public void handlePlaceOrder(User user, HttpSession session,
            String receiverName,
            String receiverAddress,
            String receiverPhone) {

        // Create Order detail
        // Step 1
        Cart cart = cartRepository.findByUser(user);
        if (cart != null) {
            List<CartDetail> cartDetails = cart.getCartDetails();
            if (cartDetails != null) {

                // Create Order
                Order order = new Order();
                order.setUser(user);
                order.setReceiverName(receiverName);
                order.setReceiverAddress(receiverAddress);
                order.setReceiverPhone(receiverPhone);
                order.setStatus("Đang chờ xử lý(Chưa thanh toán)");
                order.setOrderDate(LocalDateTime.now());

                double sum = 0;
                for (CartDetail cd : cartDetails) {
                    sum += cd.getPrice() * cd.getQuantity();
                }
                order.setTotalPrice(sum);
                order = orderRepository.save(order);

                for (CartDetail cd : cartDetails) {
                    OrderDetail orderDetail = new OrderDetail();
                    orderDetail.setOrder(order);
                    orderDetail.setProduct(cd.getProduct());
                    orderDetail.setQuantity(cd.getQuantity());
                    orderDetail.setPrice(cd.getPrice());
                    orderDetailRepository.save(orderDetail);
                }
            }
            // Step 2 delete cartDetail and cart
            for (CartDetail cd : cartDetails) {
                long currentQuantity = cd.getProduct().getQuantity();
                long orderQuantity = cd.getQuantity();

                if (currentQuantity < orderQuantity) {
                    throw new IllegalArgumentException("Product quantity less than order quantity");
                }

                cd.getProduct().setQuantity(cd.getProduct().getQuantity() - cd.getQuantity());
                productRepository.save(cd.getProduct());
                cartDetailRepository.deleteById(cd.getId());
            }
            cart.setUser(null);
            cart.setCartDetails(null);
            user.setCart(null);
            cartRepository.deleteById(cart.getId());

            // Step 3 Update session
            // Thanh toan het cart nen set cart.sum = 0
            session.setAttribute("sum", 0);
        }
    }

    public Page<Product> getAllProducts(Pageable page) {
        return productRepository.findAll(page);
    }

    public Page<Product> getAllProductsSpec(Pageable page, String name) {
        return productRepository.findAll(ProductSpec.nameLike(name), page);
    }

    public List<Product> getBestSellingProducts(int amount) {
        List<Product> bestSellingProducts = productRepository.findAll();
        bestSellingProducts.sort((p1, p2) -> p2.getSold() > p1.getSold() ? 1 : -1);
        return bestSellingProducts.stream().limit(amount).collect(Collectors.toList());
    }
}
