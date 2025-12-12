package com.example.product.request;

import com.example.product.dto.Product;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public class ProductRequest {
    private Product product;
    private int quantity;
}
