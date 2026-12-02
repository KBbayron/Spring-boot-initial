package com.example.store.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.store.dto.response.ProductResponse;
import com.example.store.entity.Product;
import com.example.store.repository.ProductRepository;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping
public List<ProductResponse> getAllProducts() {
        // 1. Fetch all products from DB
        List<Product> products = productRepository.findAll();

        // 2. Map them to DTOs
        return products.stream().map(product -> {
            ProductResponse dto = new ProductResponse();
            dto.setId(product.getId());
            dto.setName(product.getName());
            dto.setDescription(product.getDescription());
            dto.setPrice(product.getPrice());
            dto.setStock(product.getStock());
            
            // Safely get the category name
            if (product.getCategory() != null) {
                dto.setCategoryName(product.getCategory().getName());
            }
            return dto;
        }).collect(Collectors.toList());
    }
}