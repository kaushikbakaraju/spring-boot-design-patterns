package com.example.designpatterns.behavioral.strategy.implementation;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class FlatDiscountStrategy implements DiscountStrategy {
    private final BigDecimal flatAmount;
    public FlatDiscountStrategy(BigDecimal flatAmount) { this.flatAmount = flatAmount; }

    @Override
    public BigDecimal apply(BigDecimal originalPrice, int quantity) {
        BigDecimal total = originalPrice.multiply(new BigDecimal(quantity));
        return total.subtract(flatAmount).max(BigDecimal.ZERO).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String describe() { return "Flat $" + flatAmount + " off total"; }
    @Override
    public String getStrategyName() { return "FLAT"; }
}
