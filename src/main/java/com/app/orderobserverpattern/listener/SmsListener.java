package com.app.orderobserverpattern.listener;

import com.app.orderobserverpattern.event.OrderPlacedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class SmsListener {

    @EventListener
    public void sendSms(
            OrderPlacedEvent event) {

        System.out.println(
                "SMS SENT for order: "
                        + event.getOrder().getOrderId()
        );
    }
}