package com.example.designpatterns.behavioral.interpreter.implementation;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class FixedDiscountExpression implements DiscountExpression {
    private final BigDecimal amount;
    public FixedDiscountExpression(BigDecimal amount) { this.amount = amount; }

    @Override
    public BigDecimal interpret(BigDecimal price, int quantity) {
        return price.multiply(new BigDecimal(quantity)).subtract(amount).max(BigDecimal.ZERO).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String describe() { return "Fixed discount of $" + amount; }
}
