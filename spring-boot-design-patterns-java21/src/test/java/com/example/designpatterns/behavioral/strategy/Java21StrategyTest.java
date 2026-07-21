package com.example.designpatterns.behavioral.strategy;

import com.example.designpatterns.behavioral.strategy.implementation.SmartDiscountStrategy;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class Java21StrategyTest {

    @Test
    void smartStrategyWithFlatDiscount() {
        var strategy = new SmartDiscountStrategy(new BigDecimal("10.00"));
        assertEquals(new BigDecimal("90.00"), strategy.apply(new BigDecimal("100.00"), 1));
    }

    @Test
    void smartStrategyWithPercentage() {
        var strategy = new SmartDiscountStrategy(20);
        assertEquals(new BigDecimal("80.00"), strategy.apply(new BigDecimal("100.00"), 1));
    }

    @Test
    void smartStrategyWithVipCode() {
        var strategy = new SmartDiscountStrategy("VIP");
        assertEquals(new BigDecimal("80.00"), strategy.apply(new BigDecimal("100.00"), 1));
    }

    @Test
    void patternMatchingDescribeUsesSwitch() {
        var flatStrategy = new SmartDiscountStrategy(new BigDecimal("5.00"));
        var pctStrategy = new SmartDiscountStrategy(15);
        var codeStrategy = new SmartDiscountStrategy("STAFF");
        assertTrue(flatStrategy.describe().contains("flat"));
        assertTrue(pctStrategy.describe().contains("15%"));
        assertTrue(codeStrategy.describe().contains("STAFF"));
    }
}
