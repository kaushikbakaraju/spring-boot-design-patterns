package com.example.designpatterns.structural.decorator.implementation;

import java.math.BigDecimal;

public interface PriceCalculator {
    BigDecimal calculate(BigDecimal basePrice);
    String describe();
}
