package com.example.designpatterns.structural.facade.service;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.UUID;

@Component
public class OrderSubsystem {
    public String createOrder(String customerId, String productId, int quantity, BigDecimal amount) {
        return "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
