package com.app.orderobserverpattern.event;
import com.app.orderobserverpattern.model.Order;
import lombok.Getter;

@Getter
public class OrderPlacedEvent {
    private final Order order;

    public OrderPlacedEvent(Order order) {
        this.order = order;
    }

}