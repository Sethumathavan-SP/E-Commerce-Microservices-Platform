package com.online_shopping.Product_Service.controller;

import com.online_shopping.Product_Service.DTO.ProductRequest;
import com.online_shopping.Product_Service.DTO.ProductResponse;
import com.online_shopping.Product_Service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class ProductController {
        private final ProductService productService;

        @PostMapping
        @ResponseStatus(HttpStatus.CREATED)
        public ProductResponse createProduct(@RequestBody ProductRequest product) {
                return productService.createProduct(product);
        }

        @GetMapping
        @ResponseStatus(HttpStatus.OK)
        public List<ProductResponse> getAllProduct() {
                return productService.getAllProducts();
        }
}
