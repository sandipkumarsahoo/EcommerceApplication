package com.ecomerce.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecomerce.demo.model.Product;
import com.ecomerce.demo.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Product save(Product product) {
        return repo.save(product);
    }

    public List<Product> getAll() {
        return repo.findAll();
    }
}

