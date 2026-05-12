package com.app.orderobserverpattern.listener;

import com.app.orderobserverpattern.event.OrderPlacedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class EmailListener {

    @EventListener
    public void sendEmail(
            OrderPlacedEvent event) {

        System.out.println(
                "EMAIL SENT for order: "
                        + event.getOrder().getOrderId()
        );
    }
}