package com.example.product.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ProductResponse {
    private int freeItems;
    private double totalPrice;
    private double totalAmountPaid;
    private double discount;
}
