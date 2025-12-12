package com.example.product.service;

import com.example.product.request.ProductRequest;
import com.example.product.response.ProductResponse;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    public ProductResponse calculateProductDiscount(ProductRequest productRequest){
        int freeItems=productRequest.getQuantity()/2;
        double totalPrice=productRequest.getQuantity()*productRequest.getProduct().getPrice();
        double totalAmountPaid=freeItems*productRequest.getProduct().getPrice();
        double discount=totalPrice-totalAmountPaid;
        return ProductResponse.builder().freeItems(freeItems).
                totalPrice(totalPrice).
                totalAmountPaid(totalAmountPaid).
                discount(discount).
                build();
    }
}
