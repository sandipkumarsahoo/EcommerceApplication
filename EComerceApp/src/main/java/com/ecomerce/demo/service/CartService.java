package com.ecomerce.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecomerce.demo.model.CartItem;
import com.ecomerce.demo.repository.CartRepository;

@Service
public class CartService {

    private final CartRepository repo;

    public CartService(CartRepository repo) {
        this.repo = repo;
    }

    public CartItem add(CartItem item) {
        return repo.save(item);
    }

    public List<CartItem> view() {
        return repo.findAll();
    }

    public void clear() {
        repo.deleteAll();
    }
}

