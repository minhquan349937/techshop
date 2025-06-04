package com.example.techshop.controller.admin;

import com.example.techshop.domain.CartDetail;
import com.example.techshop.domain.Order;
import com.example.techshop.domain.OrderDetail;
import com.example.techshop.domain.Product;
import com.example.techshop.domain.request.PaymentRequest;
import com.example.techshop.domain.request.WebhookRequest;
import com.example.techshop.repository.OrderDetailRepository;
import com.example.techshop.repository.OrderRepository;
import com.example.techshop.repository.ProductRepository;
import com.example.techshop.service.OrderService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import vn.payos.PayOS;
import vn.payos.type.CheckoutResponseData;
import vn.payos.type.ItemData;
import vn.payos.type.PaymentData;

import java.util.*;

@Controller
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;

    @GetMapping("/admin/order")
    public String getOrderTable(Model model, @RequestParam("page") Optional<String> optionalPage) {
        int page = 1;
        try {
            if (optionalPage.isPresent()) {
                page = Integer.parseInt(optionalPage.get());
            } else {
                // page = 1
            }
        } catch (Exception e) {
            // page = 1
        }
        Pageable pageable = PageRequest.of(page - 1, 5);
        Page<Order> orders = orderService.getAllOrders(pageable);
        List<Order> listOrder = orders.getContent();

        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", orders.getTotalPages());

        model.addAttribute("orders", listOrder);
        return "admin/order/show";

    }

    @GetMapping("/admin/order/{id}")
    public String getOrderDetailPage(Model model, @PathVariable long id) {
        Order order = orderService.getOrderById(id).get();
        List<OrderDetail> arrOrderDetails = order.getOrderDetails();
        model.addAttribute("orderDetails", arrOrderDetails);
        return "admin/order/detail";
    }
    @GetMapping("/admin/order/update/{id}")
    public String getUpdateOrderPage(Model model, @PathVariable Long id) {
        Order order = orderService.getOrderById(id).get();
        model.addAttribute("updateOrder", order);
        return "admin/order/update";
    }
    @PostMapping("/admin/order/update")
    public String updateOrder(@ModelAttribute("updateOrder") Order order) {

        orderService.handleUpdateOrder(order);
        return "redirect:/admin/order";
    }
    @GetMapping("/admin/order/delete/{id}")
    public String getDeleteOrderPage(Model model, @PathVariable Long id) {
        Order order = orderService.getOrderById(id).get();
        model.addAttribute("id", id);
        model.addAttribute("deleteOrder", order);
        return "admin/order/delete";
    }

    @PostMapping("/admin/order/delete")
    public String deleteOrder(Model model, @ModelAttribute("deleteOrder") Order order) {
        orderService.handleDeleteOrder(order);

        return "redirect:/admin/order";
    }
}
