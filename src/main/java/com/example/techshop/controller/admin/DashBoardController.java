package com.example.techshop.controller.admin;

import com.example.techshop.service.OrderService;
import com.example.techshop.service.ProductService;
import com.example.techshop.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class DashBoardController {

    private final UserService userService;
    private final ProductService productService;
    private final OrderService orderService;

    @GetMapping("/admin")
    public String getDashboardPage(Model model){
        model.addAttribute("countProducts", userService.countProducts());
        model.addAttribute("countUsers", userService.countUsers());
        model.addAttribute("countOrders", userService.countOrders());
        model.addAttribute("bestSellingProducts", productService.getBestSellingProducts(5));
        model.addAttribute("recentOrders", orderService.getRecentOrders(10));
        return "admin/dashboard/show";
    }
}
