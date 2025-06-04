package com.example.techshop.controller.client;

import com.example.techshop.domain.Cart;
import com.example.techshop.domain.CartDetail;
import com.example.techshop.domain.User;
import com.example.techshop.repository.CartDetailRepository;
import com.example.techshop.repository.CartRepository;
import com.example.techshop.repository.UserRepository;
import com.example.techshop.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.http.ResponseEntity;

import java.util.List;


class CartRequest {
    private long quantity;
    private long productId;

    public long getQuantity() {
        return quantity;
    }

    public void setQuantity(long quantity) {
        this.quantity = quantity;
    }

    public long getProductId() {
        return productId;
    }

    public void setProductId(long productId) {
        this.productId = productId;
    }
}

@RestController
@RequiredArgsConstructor
public class CartAPI {

    private final ProductService productService;
    private final CartRepository cartRepository;
    private final CartDetailRepository cartDetailRepository;
    private final UserRepository userRepository;

    @PostMapping("/api/add-product-to-cart")
    public ResponseEntity<Integer> addProductToCart(
            @RequestBody CartRequest cartRequest,
            HttpServletRequest request) {

        HttpSession session = request.getSession(false);
        String email = (String) session.getAttribute("email");
        productService.handleAddProductToCart(email, cartRequest.getProductId(), session,
                cartRequest.getQuantity());

        int sum = (int) session.getAttribute("sum");

        return ResponseEntity.ok().body(sum);
    }

    @PostMapping("/cart/update")
    @ResponseBody
    public String updateCart(@RequestParam Long productId,
                             @RequestParam int quantity,
                             HttpServletRequest request) {
//        // Lấy giỏ hàng từ session
//        List<CartDetail> cart = (List<CartDetail>) session.getAttribute("cart");

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("id") == null) {
            return "fail";
        }

        long userId = (long) session.getAttribute("id");
        User user = userRepository.findById(userId);

        Cart cart = productService.getCartByUser(user);
        if (cart != null) {
            for (CartDetail item : cart.getCartDetails()) {
                if (item.getProduct().getId() == productId) {
                    item.setQuantity(quantity);
                    break;
                }
            }
            cartRepository.save(cart); // bạn cần có hàm này
            return "success";
        }

        return "fail";
    }


}
