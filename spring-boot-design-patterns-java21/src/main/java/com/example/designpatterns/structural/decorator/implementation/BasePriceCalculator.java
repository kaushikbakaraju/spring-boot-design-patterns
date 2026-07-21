package com.example.designpatterns.structural.decorator.implementation;

import java.math.BigDecimal;

public class BasePriceCalculator implements PriceCalculator {
    @Override
    public BigDecimal calculate(BigDecimal basePrice) { return basePrice; }
    @Override
    public String describe() { return "Base: $" + basePrice; }
    private BigDecimal basePrice;
    public BasePriceCalculator(BigDecimal base) { this.basePrice = base; }
}
