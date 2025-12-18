package com.ecomerce.demo.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecomerce.demo.model.OrderEntity;
import com.ecomerce.demo.service.CartService;
import com.ecomerce.demo.service.OrderService;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;
    private final CartService cartService;

    public OrderController(OrderService orderService, CartService cartService) {
        this.orderService = orderService;
        this.cartService = cartService;
    }

    @PostMapping("/{amount}")
    public OrderEntity place(@PathVariable double amount) {
        cartService.clear();
        return orderService.placeOrder(amount);
    }
}

