package com.ecomerce.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecomerce.demo.model.CartItem;

public interface CartRepository extends JpaRepository<CartItem, Long> {
}

