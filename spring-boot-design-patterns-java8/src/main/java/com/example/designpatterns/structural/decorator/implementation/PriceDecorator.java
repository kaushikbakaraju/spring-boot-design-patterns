package com.example.designpatterns.structural.decorator.implementation;

import java.math.BigDecimal;

public abstract class PriceDecorator implements PriceCalculator {
    protected final PriceCalculator wrapped;
    protected PriceDecorator(PriceCalculator wrapped) { this.wrapped = wrapped; }
}
