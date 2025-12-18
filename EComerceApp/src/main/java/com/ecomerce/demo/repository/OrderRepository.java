package com.ecomerce.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecomerce.demo.model.OrderEntity;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
}

