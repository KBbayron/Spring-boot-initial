package com.example.store.controller;

import com.example.store.dto.response.CategoryResponse;
import com.example.store.dto.response.ProductResponse;
import com.example.store.entity.Category;
import com.example.store.entity.Product;
import com.example.store.repository.CategoryRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryRepository categoryRepository;

    public CategoryController(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @GetMapping
    @Transactional(readOnly = true) // Crucial for mapping lazy-loaded nested lists
    public List<CategoryResponse> getAllCategories() {
        
        List<Category> categories = categoryRepository.findAll();

        return categories.stream().map(category -> {
            CategoryResponse dto = new CategoryResponse();
            dto.setId(category.getId());
            dto.setName(category.getName());
            dto.setCreatedAt(category.getCreatedAt());
            dto.setUpdatedAt(category.getUpdatedAt());

            // Map the list of products belonging to this category
            if (category.getProducts() != null) {
                List<ProductResponse> products = category.getProducts().stream().map(product -> {
                    ProductResponse pDto = new ProductResponse();
                    pDto.setId(product.getId());
                    pDto.setName(product.getName());
                    pDto.setDescription(product.getDescription());
                    pDto.setPrice(product.getPrice());
                    pDto.setStock(product.getStock());
                    pDto.setCategoryName(category.getName()); // Assigning parent category name
                    pDto.setCreatedAt(product.getCreatedAt());
                    pDto.setUpdatedAt(product.getUpdatedAt());
                    return pDto;
                }).collect(Collectors.toList());
                
                dto.setProducts(products);
            }
            return dto;
        }).collect(Collectors.toList());
    }
}