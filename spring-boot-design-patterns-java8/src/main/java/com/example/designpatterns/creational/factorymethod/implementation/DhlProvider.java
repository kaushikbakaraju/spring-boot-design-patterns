package com.example.designpatterns.creational.factorymethod.implementation;

import java.math.BigDecimal;
import java.util.UUID;

public class DhlProvider implements ShippingProvider {

    @Override
    public String generateTrackingNumber() {
        return "DHL-" + UUID.randomUUID().toString().substring(0, 12).toUpperCase();
    }

    @Override
    public BigDecimal calculateCost(BigDecimal weightKg) {
        return new BigDecimal("5.00").add(weightKg.multiply(new BigDecimal("1.50")));
    }

    @Override
    public String getProviderName() { return "DHL"; }

    @Override
    public int estimatedDeliveryDays() { return 5; }
}
