package com.example.designpatterns.structural.facade.service;

import org.springframework.stereotype.Component;
import java.util.HashMap;
import java.util.Map;

@Component
public class InventorySubsystem {
    private final Map<String, Integer> stock = new HashMap<String, Integer>() {{
        put("PROD-001", 100); put("PROD-002", 50); put("PROD-003", 0);
    }};

    public boolean checkStock(String productId, int quantity) {
        return stock.getOrDefault(productId, 0) >= quantity;
    }

    public void reserve(String productId, int quantity) {
        stock.merge(productId, -quantity, Integer::sum);
    }

    public void release(String productId, int quantity) {
        stock.merge(productId, quantity, Integer::sum);
    }

    public Map<String, Integer> getStock() { return new HashMap<>(stock); }
}
