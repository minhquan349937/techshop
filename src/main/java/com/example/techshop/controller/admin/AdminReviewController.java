package com.example.techshop.controller.admin;

import com.example.techshop.domain.Review;
import com.example.techshop.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class AdminReviewController {

    private final ReviewService reviewService;

    @GetMapping("/admin/review")
    public String getBrandPage(Model model){
        model.addAttribute("reviews", reviewService.findAll());
        return "admin/review/show";
    }

    @GetMapping("/admin/deleteReview/{id}")
    public String deleteReview(@PathVariable Long id, Model model){
        Review review = reviewService.findById(id);

        if(review == null){
            return "redirect:/admin/review";
        }

        model.addAttribute("id", id);
        model.addAttribute("reviewDelete", review);
        return "admin/review/deleteReview";
    }

    @PostMapping("/admin/delete/{id}")
    public String deleteReview(@PathVariable Long id){
        reviewService.deleteReviewByID(id);

        return "redirect:/admin/review";
    }
}
