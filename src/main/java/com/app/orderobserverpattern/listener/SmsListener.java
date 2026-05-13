package com.app.orderobserverpattern.listener;

import com.app.orderobserverpattern.event.OrderPlacedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class SmsListener {
    private static final Logger log =
            LoggerFactory.getLogger(
                    SmsListener.class
            );
    @Async
    @EventListener
    public void sendSms(OrderPlacedEvent event) {
        log.info(
                "SMS SENT | Thread={} | CorrelationId={}",
                Thread.currentThread().getName(),
                MDC.get("correlationId")
        );
    }
}