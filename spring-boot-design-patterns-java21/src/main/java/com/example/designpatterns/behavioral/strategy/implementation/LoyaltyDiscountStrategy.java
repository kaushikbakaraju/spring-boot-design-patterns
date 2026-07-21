package com.example.designpatterns.behavioral.strategy.implementation;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class LoyaltyDiscountStrategy implements DiscountStrategy {
    private final int loyaltyPoints;

    public LoyaltyDiscountStrategy(int loyaltyPoints) { this.loyaltyPoints = loyaltyPoints; }

    @Override
    public BigDecimal apply(BigDecimal originalPrice, int quantity) {
        BigDecimal total = originalPrice.multiply(new BigDecimal(quantity));
        BigDecimal discountRate = new BigDecimal(Math.min(loyaltyPoints / 1000, 20)).divide(new BigDecimal("100"));
        return total.multiply(BigDecimal.ONE.subtract(discountRate)).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String describe() { return "Loyalty discount: " + Math.min(loyaltyPoints / 1000, 20) + "% (based on " + loyaltyPoints + " points)"; }
    @Override
    public String getStrategyName() { return "LOYALTY"; }
}
