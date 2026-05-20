package com.example.ss5_03_04.service.impl;

import com.example.ss5_03_04.model.entity.Product;
import com.example.ss5_03_04.repository.ProductRepository;
import com.example.ss5_03_04.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProductImplService implements ProductService {
    @Autowired ProductRepository productRepository;
    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product insertProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Product updateProduct(Long id, Product product) {
        productRepository.findById(id).orElseThrow(()-> new RuntimeException("Không tìm thấy sản phẩm với id: " + id));
        product.setId(id);
        return productRepository.save(product);
    }

    @Override
    public boolean deleteProduct(Long id) {
        productRepository.findById(id).orElseThrow(()-> new RuntimeException("Không tìm thấy sản phẩm với id: " + id));
        productRepository.deleteById(id);
        return true;
    }

    @Override
    public Product getIdProduct(Long id) {
        return productRepository.findById(id).orElseThrow(()-> new RuntimeException("Không tìm thấy sản phẩm với id: " + id));
    }
}
