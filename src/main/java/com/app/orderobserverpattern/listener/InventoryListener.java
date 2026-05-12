package com.app.orderobserverpattern.listener;

import com.app.orderobserverpattern.event.OrderPlacedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class InventoryListener {

    @EventListener
    public void updateInventory(
            OrderPlacedEvent event) {

        System.out.println(
                "Inventory updated for: "
                        + event.getOrder().getProductName()
        );
    }
}