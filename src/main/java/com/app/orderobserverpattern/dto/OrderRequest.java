package com.app.orderobserverpattern.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class OrderRequest {
    // Getters
    private String orderId;
    private String productName;
    private int quantity;
    private int price;

    // Constructor
    public OrderRequest(String orderId, String productName, int quantity, int price) {
        this.orderId = orderId;
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

}