package com.example.ss5_03_04.repository;

import com.example.ss5_03_04.model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
