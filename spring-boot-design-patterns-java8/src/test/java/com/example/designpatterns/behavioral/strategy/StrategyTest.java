package com.example.designpatterns.behavioral.strategy;

import com.example.designpatterns.behavioral.strategy.implementation.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class StrategyTest {
    @Test
    void flatDiscountSubtractsFixedAmount() {
        DiscountStrategy s = new FlatDiscountStrategy(new BigDecimal("10.00"));
        assertEquals(new BigDecimal("90.00"), s.apply(new BigDecimal("100.00"), 1));
    }

    @Test
    void percentageDiscountAppliesPercentage() {
        DiscountStrategy s = new PercentageDiscountStrategy(new BigDecimal("20"));
        assertEquals(new BigDecimal("80.00"), s.apply(new BigDecimal("100.00"), 1));
    }

    @Test
    void loyaltyDiscountScalesWithPoints() {
        DiscountStrategy s = new LoyaltyDiscountStrategy(10000);
        BigDecimal result = s.apply(new BigDecimal("100.00"), 1);
        assertTrue(result.compareTo(new BigDecimal("100.00")) < 0);
    }

    @Test
    void strategiesAreInterchangeable() {
        DiscountStrategy[] strategies = {
            new FlatDiscountStrategy(new BigDecimal("5.00")),
            new PercentageDiscountStrategy(new BigDecimal("10")),
            new LoyaltyDiscountStrategy(5000)
        };
        for (DiscountStrategy s : strategies) {
            BigDecimal result = s.apply(new BigDecimal("100.00"), 1);
            assertNotNull(result);
            assertTrue(result.compareTo(BigDecimal.ZERO) >= 0);
        }
    }
}
