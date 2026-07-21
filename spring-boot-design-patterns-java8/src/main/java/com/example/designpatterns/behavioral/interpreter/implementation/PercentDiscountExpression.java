package com.example.designpatterns.behavioral.interpreter.implementation;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PercentDiscountExpression implements DiscountExpression {
    private final BigDecimal percent;
    public PercentDiscountExpression(BigDecimal percent) { this.percent = percent; }

    @Override
    public BigDecimal interpret(BigDecimal price, int quantity) {
        BigDecimal total = price.multiply(new BigDecimal(quantity));
        return total.multiply(BigDecimal.ONE.subtract(percent.divide(new BigDecimal("100")))).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String describe() { return percent + "% discount"; }
}
