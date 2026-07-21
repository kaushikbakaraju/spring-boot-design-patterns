package com.example.designpatterns.behavioral.strategy.implementation;

import java.math.BigDecimal;

public interface DiscountStrategy {
    BigDecimal apply(BigDecimal originalPrice, int quantity);
    String describe();
    String getStrategyName();
}
