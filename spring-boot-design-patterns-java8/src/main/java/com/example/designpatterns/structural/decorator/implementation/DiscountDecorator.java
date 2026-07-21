package com.example.designpatterns.structural.decorator.implementation;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class DiscountDecorator extends PriceDecorator {
    private final BigDecimal discountRate;
    public DiscountDecorator(PriceCalculator wrapped, BigDecimal discountRate) {
        super(wrapped);
        this.discountRate = discountRate;
    }
    @Override
    public BigDecimal calculate(BigDecimal basePrice) {
        BigDecimal subtotal = wrapped.calculate(basePrice);
        return subtotal.multiply(BigDecimal.ONE.subtract(discountRate)).setScale(2, RoundingMode.HALF_UP);
    }
    @Override
    public String describe() {
        return wrapped.describe() + String.format(" - Discount(%.0f%%)", discountRate.multiply(new BigDecimal("100")));
    }
}
