package com.example.designpatterns.structural.decorator.implementation;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class TaxDecorator extends PriceDecorator {
    private final BigDecimal taxRate;
    public TaxDecorator(PriceCalculator wrapped, BigDecimal taxRate) {
        super(wrapped);
        this.taxRate = taxRate;
    }
    @Override
    public BigDecimal calculate(BigDecimal basePrice) {
        BigDecimal subtotal = wrapped.calculate(basePrice);
        return subtotal.multiply(BigDecimal.ONE.add(taxRate)).setScale(2, RoundingMode.HALF_UP);
    }
    @Override
    public String describe() {
        return wrapped.describe() + String.format(" + Tax(%.0f%%)", taxRate.multiply(new BigDecimal("100")));
    }
}
