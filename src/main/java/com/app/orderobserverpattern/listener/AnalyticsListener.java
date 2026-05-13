package com.app.orderobserverpattern.listener;

import com.app.orderobserverpattern.event.OrderPlacedEvent;
import org.slf4j.MDC;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class AnalyticsListener {
    private static final Logger log =
            LoggerFactory.getLogger(
                    AnalyticsListener.class
            );
    @Async
    @EventListener
    public void pushAnalytics(OrderPlacedEvent event) {
        log.info(
                "Analytics SENT | Thread={} | CorrelationId={}",
                Thread.currentThread().getName(),
                MDC.get("correlationId")
        );
    }
}