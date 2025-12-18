package com.ecomerce.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecomerce.demo.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}

