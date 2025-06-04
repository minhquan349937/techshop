package com.example.techshop.controller.employee;

import com.example.techshop.domain.Order;
import com.example.techshop.domain.OrderDetail;
import com.example.techshop.repository.OrderDetailRepository;
import com.example.techshop.repository.OrderRepository;
import com.example.techshop.repository.ProductRepository;
import com.example.techshop.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
public class EmployeeOrderController {

    private final OrderService orderService;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;

    @GetMapping("/employee/order")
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
        return "employee/order/show";

    }

    @GetMapping("/employee/order/{id}")
    public String getOrderDetailPage(Model model, @PathVariable long id) {
        Order order = orderService.getOrderById(id).get();
        List<OrderDetail> arrOrderDetails = order.getOrderDetails();
        model.addAttribute("orderDetails", arrOrderDetails);
        return "employee/order/detail";
    }
    @GetMapping("/employee/order/update/{id}")
    public String getUpdateOrderPage(Model model, @PathVariable Long id) {
        Order order = orderService.getOrderById(id).get();
        model.addAttribute("updateOrder", order);
        return "employee/order/update";
    }
    @PostMapping("/employee/order/update")
    public String updateOrder(@ModelAttribute("updateOrder") Order order) {

        orderService.handleUpdateOrder(order);
        return "redirect:/employee/order";
    }
    @GetMapping("/employee/order/delete/{id}")
    public String getDeleteOrderPage(Model model, @PathVariable Long id) {
        Order order = orderService.getOrderById(id).get();
        model.addAttribute("id", id);
        model.addAttribute("deleteOrder", order);
        return "employee/order/delete";
    }

    @PostMapping("/employee/order/delete")
    public String deleteOrder(Model model, @ModelAttribute("deleteOrder") Order order) {
        orderService.handleDeleteOrder(order);

        return "redirect:/employee/order";
    }
}
