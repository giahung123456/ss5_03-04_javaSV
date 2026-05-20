package com.example.ss5_03_04.controller;

import com.example.ss5_03_04.model.dto.response.ApiDataResponse;
import com.example.ss5_03_04.model.entity.Product;
import com.example.ss5_03_04.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.function.EntityResponse;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    @Autowired
    ProductService productService;
    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Product>>> getAllProducts() {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "lấy dữ liệu thành công",
                productService.getAllProducts(),
                HttpStatus.OK

        ),HttpStatus.OK) ;


    }
    @PostMapping
    public ResponseEntity<ApiDataResponse<Product>> insertProduct(@RequestBody Product product) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "thêm dữ liệu thành công",
                productService.insertProduct(product),
                HttpStatus.CREATED
        ),HttpStatus.CREATED);
    }
    @PutMapping("{id}")
    public ResponseEntity<ApiDataResponse<Product>> updateProduct(@PathVariable Long id,@RequestBody Product product) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "cập nhật dữ liệu thành công",
                productService.updateProduct(id,product),
                HttpStatus.OK
        ),HttpStatus.OK);
    }
    @DeleteMapping("{id}")
    public ResponseEntity<ApiDataResponse<Boolean>> deleteProduct(@PathVariable Long id) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "xóa dữ liệu với id : " + id + " thành công",
                productService.deleteProduct(id),
                HttpStatus.NO_CONTENT
        ),HttpStatus.NO_CONTENT);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Product>> getIdProduct(@PathVariable Long id) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "lấy dữ liệu với id : " + id + " thành công",
                productService.getIdProduct(id),
                HttpStatus.OK
        ), HttpStatus.OK);
    }


}
