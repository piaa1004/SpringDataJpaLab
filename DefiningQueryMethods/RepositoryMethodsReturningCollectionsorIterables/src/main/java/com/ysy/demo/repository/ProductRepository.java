package com.ysy.demo.repository;

import com.ysy.demo.entity.Product;
import com.ysy.demo.wrapper.Products;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.util.Streamable;

public interface ProductRepository extends JpaRepository<Product, Long> {
    
    Streamable<Product> findByDescriptionContaining(String description);
    
    Products findAllByDescriptionContaining(String description);
}
