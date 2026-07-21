package com.example.designpatterns.creational.factorymethod.implementation;

import java.math.BigDecimal;
import java.util.UUID;

public class UpsProvider implements ShippingProvider {

    @Override
    public String generateTrackingNumber() {
        return "UPS-" + UUID.randomUUID().toString().substring(0, 12).toUpperCase();
    }

    @Override
    public BigDecimal calculateCost(BigDecimal weightKg) {
        return new BigDecimal("6.75").add(weightKg.multiply(new BigDecimal("1.90")));
    }

    @Override
    public String getProviderName() { return "UPS"; }

    @Override
    public int estimatedDeliveryDays() { return 3; }
}
