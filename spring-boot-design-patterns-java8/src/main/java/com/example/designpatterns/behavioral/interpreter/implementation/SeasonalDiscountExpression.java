package com.example.designpatterns.behavioral.interpreter.implementation;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class SeasonalDiscountExpression implements DiscountExpression {
    private final String season;
    public SeasonalDiscountExpression(String season) { this.season = season; }

    private BigDecimal getSeasonalRate() {
        switch (season.toUpperCase()) {
            case "SUMMER": return new BigDecimal("0.15");
            case "WINTER": return new BigDecimal("0.20");
            case "BLACK_FRIDAY": return new BigDecimal("0.50");
            default: return new BigDecimal("0.05");
        }
    }

    @Override
    public BigDecimal interpret(BigDecimal price, int quantity) {
        BigDecimal total = price.multiply(new BigDecimal(quantity));
        return total.multiply(BigDecimal.ONE.subtract(getSeasonalRate())).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String describe() { return "Seasonal (" + season + ") discount: " + getSeasonalRate().multiply(new BigDecimal("100")) + "%"; }
}
