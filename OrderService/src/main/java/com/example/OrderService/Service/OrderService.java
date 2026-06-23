package com.example.OrderService.Service;

import com.example.OrderService.DTO.OrderRequest;
import com.example.OrderService.Entity.Order;
import com.example.OrderService.Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class OrderService {

    @Autowired
    OrderRepository orderRepository;

    public void placeOrder(OrderRequest request, String username) {

        double total = request.getQuantity() * request.getPrice();

    }

    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public List<Order> getOrders(String username){
        return orderRepository.findByUsername(username);
    }

    public Order cancelOrder(Long orderId) {
        Order order = getOrderById(orderId);
        order.setStatus("CANCELLED");
        return orderRepository.save(order);
    }
}
