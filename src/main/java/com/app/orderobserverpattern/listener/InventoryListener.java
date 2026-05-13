package com.app.orderobserverpattern.listener;

import com.app.orderobserverpattern.event.OrderPlacedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class InventoryListener {
    private static final Logger log =
            LoggerFactory.getLogger(
                    InventoryListener.class
            );
    @Async
    @EventListener
    public void updateInventory(OrderPlacedEvent event) {
        log.info(
                "Inventory updated for order: {} | Thread={} | CorrelationId={}",
                event.getOrder().getOrderId(),
                Thread.currentThread().getName(),
                log.getName()
        );
    }
}