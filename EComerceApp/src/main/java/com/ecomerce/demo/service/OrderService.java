package com.ecomerce.demo.service;

import org.springframework.stereotype.Service;

import com.ecomerce.demo.model.OrderEntity;
import com.ecomerce.demo.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository repo;

    public OrderService(OrderRepository repo) {
        this.repo = repo;
    }

    public OrderEntity placeOrder(double amount) {
        OrderEntity order = new OrderEntity();
        order.setTotalAmount(amount);
        order.setStatus("PAID");
        return repo.save(order);
    }
}

