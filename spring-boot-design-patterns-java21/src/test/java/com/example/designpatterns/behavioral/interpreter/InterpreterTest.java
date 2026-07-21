package com.example.designpatterns.behavioral.interpreter;

import com.example.designpatterns.behavioral.interpreter.implementation.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class InterpreterTest {
    @Test
    void parsesFixedExpression() {
        DiscountExpression expr = DiscountExpressionParser.parse("FIXED:25");
        assertInstanceOf(FixedDiscountExpression.class, expr);
        assertEquals(new BigDecimal("75.00"), expr.interpret(new BigDecimal("100.00"), 1));
    }

    @Test
    void parsesPercentExpression() {
        DiscountExpression expr = DiscountExpressionParser.parse("PERCENT:20");
        assertEquals(new BigDecimal("80.00"), expr.interpret(new BigDecimal("100.00"), 1));
    }

    @Test
    void parsesSeasonalExpression() {
        DiscountExpression expr = DiscountExpressionParser.parse("SEASONAL:SUMMER");
        BigDecimal result = expr.interpret(new BigDecimal("100.00"), 1);
        assertEquals(new BigDecimal("85.00"), result);
    }

    @Test
    void blackFriday50PercentOff() {
        DiscountExpression expr = DiscountExpressionParser.parse("SEASONAL:BLACK_FRIDAY");
        assertEquals(new BigDecimal("50.00"), expr.interpret(new BigDecimal("100.00"), 1));
    }

    @Test
    void unknownTypeThrows() {
        assertThrows(IllegalArgumentException.class, () -> DiscountExpressionParser.parse("BOGO:1"));
    }

    @Test
    void invalidFormatThrows() {
        assertThrows(IllegalArgumentException.class, () -> DiscountExpressionParser.parse("FIXED-25"));
    }
}
