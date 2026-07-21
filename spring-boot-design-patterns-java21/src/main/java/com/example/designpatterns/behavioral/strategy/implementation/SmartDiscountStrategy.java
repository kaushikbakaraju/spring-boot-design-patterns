package com.example.designpatterns.behavioral.strategy.implementation;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Java 21: Uses pattern matching for instanceof (no explicit cast needed).
 * In Java 8 you write: if (obj instanceof String) { String s = (String) obj; }
 * In Java 21 you write: if (obj instanceof String s) { ... }
 */
public class SmartDiscountStrategy implements DiscountStrategy {

    private final Object discountConfig;

    public SmartDiscountStrategy(Object discountConfig) {
        this.discountConfig = discountConfig;
    }

    @Override
    public BigDecimal apply(BigDecimal originalPrice, int quantity) {
        BigDecimal total = originalPrice.multiply(new BigDecimal(quantity));

        // Java 21 pattern matching for instanceof — no cast needed
        if (discountConfig instanceof BigDecimal flatAmount) {
            return total.subtract(flatAmount).max(BigDecimal.ZERO).setScale(2, RoundingMode.HALF_UP);
        } else if (discountConfig instanceof Integer percentage) {
            return total.multiply(BigDecimal.ONE.subtract(new BigDecimal(percentage).divide(new BigDecimal("100"))))
                    .setScale(2, RoundingMode.HALF_UP);
        } else if (discountConfig instanceof String code) {
            return switch (code.toUpperCase()) {
                case "VIP" -> total.multiply(new BigDecimal("0.80")).setScale(2, RoundingMode.HALF_UP);
                case "STAFF" -> total.multiply(new BigDecimal("0.70")).setScale(2, RoundingMode.HALF_UP);
                default -> total;
            };
        }
        return total;
    }

    @Override
    public String describe() {
        return switch (discountConfig) {
            case BigDecimal bd -> "Smart flat discount: $" + bd;
            case Integer pct   -> "Smart percentage discount: " + pct + "%";
            case String code   -> "Smart code discount: " + code;
            default            -> "No discount";
        };
    }

    @Override
    public String getStrategyName() { return "SMART"; }
}
