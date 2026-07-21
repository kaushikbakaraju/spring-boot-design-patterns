package com.example.designpatterns.behavioral.interpreter.implementation;

import java.math.BigDecimal;

/**
 * Parser — interprets DSL expressions like "FIXED:10", "PERCENT:20", "SEASONAL:SUMMER"
 */
public class DiscountExpressionParser {
    public static DiscountExpression parse(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be empty");
        }
        String[] parts = expression.trim().split(":", 2);
        if (parts.length != 2) throw new IllegalArgumentException("Invalid expression format. Expected TYPE:VALUE, got: " + expression);

        switch (parts[0].toUpperCase()) {
            case "FIXED":    return new FixedDiscountExpression(new BigDecimal(parts[1]));
            case "PERCENT":  return new PercentDiscountExpression(new BigDecimal(parts[1]));
            case "SEASONAL": return new SeasonalDiscountExpression(parts[1]);
            default: throw new IllegalArgumentException("Unknown discount type: " + parts[0]);
        }
    }
}
