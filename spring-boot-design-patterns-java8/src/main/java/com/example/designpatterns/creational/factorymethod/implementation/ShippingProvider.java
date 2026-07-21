package com.example.designpatterns.creational.factorymethod.implementation;

import java.math.BigDecimal;

/**
 * Product interface — all shipping providers conform to this contract.
 */
public interface ShippingProvider {
    String generateTrackingNumber();
    BigDecimal calculateCost(BigDecimal weightKg);
    String getProviderName();
    int estimatedDeliveryDays();
}
