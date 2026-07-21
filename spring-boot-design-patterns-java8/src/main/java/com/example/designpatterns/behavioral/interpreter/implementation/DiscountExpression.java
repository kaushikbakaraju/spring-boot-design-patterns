package com.example.designpatterns.behavioral.interpreter.implementation;

import java.math.BigDecimal;

public interface DiscountExpression {
    BigDecimal interpret(BigDecimal price, int quantity);
    String describe();
}
