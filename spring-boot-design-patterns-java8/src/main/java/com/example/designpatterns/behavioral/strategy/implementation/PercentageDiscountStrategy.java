package com.example.designpatterns.behavioral.strategy.implementation;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PercentageDiscountStrategy implements DiscountStrategy {
    private final BigDecimal percentage;
    public PercentageDiscountStrategy(BigDecimal percentage) { this.percentage = percentage; }

    @Override
    public BigDecimal apply(BigDecimal originalPrice, int quantity) {
        BigDecimal total = originalPrice.multiply(new BigDecimal(quantity));
        BigDecimal discounted = total.multiply(BigDecimal.ONE.subtract(percentage.divide(new BigDecimal("100"))));
        return discounted.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String describe() { return percentage + "% off total price"; }
    @Override
    public String getStrategyName() { return "PERCENTAGE"; }
}
