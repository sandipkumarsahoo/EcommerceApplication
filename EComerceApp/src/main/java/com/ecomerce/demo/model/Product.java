package com.ecomerce.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "product")

public class Product {

    public Product( String name, Double price, Integer stock) {
		
		this.name = name;
		this.price = price;
		this.stock = stock;
	}
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   
    private String name;
    private Double price;
    private Integer stock;

}

