package com.example.designpatterns.creational.factorymethod.implementation;

import java.math.BigDecimal;
import java.util.UUID;

public class FedExProvider implements ShippingProvider {

    @Override
    public String generateTrackingNumber() {
        return "FDX-" + UUID.randomUUID().toString().substring(0, 12).toUpperCase();
    }

    @Override
    public BigDecimal calculateCost(BigDecimal weightKg) {
        return new BigDecimal("8.50").add(weightKg.multiply(new BigDecimal("2.20")));
    }

    @Override
    public String getProviderName() { return "FedEx"; }

    @Override
    public int estimatedDeliveryDays() { return 2; }
}
