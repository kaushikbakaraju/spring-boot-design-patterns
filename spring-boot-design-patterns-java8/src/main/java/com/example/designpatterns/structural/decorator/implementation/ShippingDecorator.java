package com.example.designpatterns.structural.decorator.implementation;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ShippingDecorator extends PriceDecorator {
    private final BigDecimal shippingFee;
    public ShippingDecorator(PriceCalculator wrapped, BigDecimal shippingFee) {
        super(wrapped);
        this.shippingFee = shippingFee;
    }
    @Override
    public BigDecimal calculate(BigDecimal basePrice) {
        return wrapped.calculate(basePrice).add(shippingFee).setScale(2, RoundingMode.HALF_UP);
    }
    @Override
    public String describe() {
        return wrapped.describe() + " + Shipping($" + shippingFee + ")";
    }
}
