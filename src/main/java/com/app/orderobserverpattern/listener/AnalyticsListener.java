package com.app.orderobserverpattern.listener;

import com.app.orderobserverpattern.event.OrderPlacedEvent;
import jakarta.annotation.PostConstruct;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class AnalyticsListener {


    @EventListener
    public void pushAnalytics(
            OrderPlacedEvent event) {

        System.out.println(
                "Analytics updated for order: "
                        + event.getOrder().getOrderId()
        );
    }
}