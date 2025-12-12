package com.example.product.controller;

import com.example.product.request.ProductRequest;
import com.example.product.response.ProductResponse;
import com.example.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    ProductService productService;

    @PostMapping("/discount")
    public ProductResponse calculateDiscount(@RequestBody ProductRequest productRequest){
       return productService.calculateProductDiscount(productRequest);

    }
}
