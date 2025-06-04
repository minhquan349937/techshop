package com.example.techshop.controller.employee;

import com.example.techshop.service.OrderService;
import com.example.techshop.service.ReviewService;
import com.example.techshop.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class EmployeeDashBoardController {

    private final UserService userService;
    private final OrderService orderService;
    private final ReviewService reviewService;

    @GetMapping("/employee")
    public String getDashboardPage(Model model){
        model.addAttribute("countProducts", userService.countProducts());
        model.addAttribute("countReviews", userService.countReviews());
        model.addAttribute("countOrders", userService.countOrders());
        model.addAttribute("recentOrders", orderService.getRecentOrders(10));
        model.addAttribute("reviewProducts", reviewService.getRecentReviews(5));
        return "employee/dashboard/show";
    }
}
