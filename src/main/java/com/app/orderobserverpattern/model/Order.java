package com.app.orderobserverpattern.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Order {
    private final String orderId;
    private final String productName;
    private final int quantity;
    private final int price;

}