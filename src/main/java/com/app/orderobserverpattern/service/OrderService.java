package com.app.orderobserverpattern.service;

import com.app.orderobserverpattern.event.OrderPlacedEvent;
import com.app.orderobserverpattern.model.Order;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final ApplicationEventPublisher publisher;

    public OrderService(
            ApplicationEventPublisher publisher) {

        this.publisher = publisher;
    }

    public void placeOrder(Order order) {

        System.out.println(
                "Order placed successfully: "
                        + order.getOrderId()
        );

        // save order in DB

        publisher.publishEvent(
                new OrderPlacedEvent(order)
        );
    }
}