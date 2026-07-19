package com.order_management.product_service.controller;

//package com.order_management.user_service.controller;
import com.order_management.product_service.Entitys.Products;
import com.order_management.product_service.repo.productRepository;
import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private productRepository productRepository;

    @GetMapping
    public List<Products> getAllProducts() {
        return productRepository.findAll();
    }

    @GetMapping("/{id}")
    public Products getProduct(@PathVariable Long id) {
        return productRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Products saveProduct(@RequestBody Products product) {
        return productRepository.save(product);
    }
}