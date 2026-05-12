package com.app.orderobserverpattern.controller;

import com.app.orderobserverpattern.dto.OrderRequest;
import com.app.orderobserverpattern.model.Order;
import com.app.orderobserverpattern.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(
            OrderService orderService) {

        this.orderService = orderService;
    }

    @PostMapping
    public String placeOrder(
            @RequestBody OrderRequest request) {

        Order order = new Order(
                request.getOrderId(),
                request.getProductName(),
                request.getQuantity(),
                request.getPrice()
        );

        orderService.placeOrder(order);

        return "Order Created";
    }
}