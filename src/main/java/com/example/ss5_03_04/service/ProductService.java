package com.example.ss5_03_04.service;

import com.example.ss5_03_04.model.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    Product insertProduct(Product product);
    Product updateProduct(Long id,Product product);
    boolean deleteProduct(Long id);
    Product getIdProduct(Long id);
}
