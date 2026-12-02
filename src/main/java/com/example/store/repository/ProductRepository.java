package com.example.store.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.store.entity.Product;

public interface ProductRepository extends JpaRepository<Product, UUID> {
}