package com.example.techshop.service;

import com.example.techshop.domain.Order;
import com.example.techshop.domain.OrderDetail;
import com.example.techshop.domain.User;
import com.example.techshop.repository.OrderDetailRepository;
import com.example.techshop.repository.OrderRepository;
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
public class OrderService {

    private final OrderRepository orderRepository;

    private final OrderDetailRepository orderDetailRepository;

    public Page<Order> getAllOrders(Pageable page) {
        return orderRepository.findAll(page);
    }
    public Optional<Order> getOrderById(long id){
        return orderRepository.findById(id);
    }
    public void handleUpdateOrder(Order order){
        Order upOrder = orderRepository.findById(order.getId()).get();
        upOrder.setStatus(order.getStatus());
        upOrder.setUpdateDate(LocalDateTime.now());
        orderRepository.save(upOrder);
    }
    public void handleDeleteOrder(Order order){
        Order delOrder = orderRepository.findById(order.getId()).get();
        // delete order_detail
        List<OrderDetail> orderDetails = delOrder.getOrderDetails();
        for (OrderDetail cd : orderDetails) {
            orderDetailRepository.deleteById(cd.getId());;
        }
        orderRepository.deleteById(order.getId());

    }
    public List<Order> findOrdersByUser(User user) {
        return orderRepository.findByUser(user);
    }

    public List<Order> getRecentOrders(int i) {
        List<Order> recentOrders = orderRepository.findAll();
        recentOrders.sort((o1,o2) -> o2.getOrderDate().compareTo(o1.getOrderDate()));
        return recentOrders
                .stream()
                .limit(i)
                .collect(Collectors.toList());
    }
}
