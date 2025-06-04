package com.example.techshop.controller.client;

import com.example.techshop.domain.Product;
import com.example.techshop.domain.Review;
import com.example.techshop.domain.User;
import com.example.techshop.service.ProductService;
import com.example.techshop.service.ReviewService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;
    private final ProductService productService;

    @PostMapping("/product/{productId}/review")
    public String addReview(@PathVariable("productId") long productId, @RequestParam("rating") int rating,
                            @RequestParam("comment") String comment, HttpSession session) {
        Product product = productService.getProductById(productId);
        if (product == null) {
            return "redirect:/";
        }

        Review review = new Review();
        review.setProduct(product);
        review.setRating(rating);
        review.setComment(comment);
        review.setUser((User) session.getAttribute("user"));
        reviewService.saveReview(review);

        return "redirect:/product/" + productId;
    }


}
