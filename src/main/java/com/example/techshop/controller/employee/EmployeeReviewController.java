package com.example.techshop.controller.employee;

import com.example.techshop.domain.Order;
import com.example.techshop.domain.Review;
import com.example.techshop.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class EmployeeReviewController {

    private final ReviewService reviewService;

    @GetMapping("/employee/review")
    public String getBrandPage(Model model){
        model.addAttribute("reviews", reviewService.findAll());
        return "employee/review/show";
    }

    @GetMapping("/employee/deleteReview/{id}")
    public String deleteReview(@PathVariable Long id, Model model){
        Review review = reviewService.findById(id);

        if(review == null){
            return "redirect:/employee/review";
        }

        model.addAttribute("id", id);
        model.addAttribute("reviewDelete", review);
        return "employee/review/deleteReview";
    }

    @PostMapping("/employee/delete/{id}")
    public String deleteReview(@PathVariable Long id){
        reviewService.deleteReviewByID(id);

        return "redirect:/employee/review";
    }
}
