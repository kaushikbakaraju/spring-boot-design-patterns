package com.example.designpatterns.structural.decorator;

import com.example.designpatterns.structural.decorator.implementation.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class DecoratorTest {
    @Test
    void baseCalculatorReturnsSamePrice() {
        PriceCalculator calc = new BasePriceCalculator(new BigDecimal("100.00"));
        assertEquals(new BigDecimal("100.00"), calc.calculate(new BigDecimal("100.00")));
    }

    @Test
    void taxDecoratorAdds8Percent() {
        PriceCalculator calc = new TaxDecorator(new BasePriceCalculator(new BigDecimal("100.00")), new BigDecimal("0.08"));
        assertEquals(new BigDecimal("108.00"), calc.calculate(new BigDecimal("100.00")));
    }

    @Test
    void discountDecoratorReducesPrice() {
        PriceCalculator calc = new DiscountDecorator(new BasePriceCalculator(new BigDecimal("100.00")), new BigDecimal("0.10"));
        assertEquals(new BigDecimal("90.00"), calc.calculate(new BigDecimal("100.00")));
    }

    @Test
    void stackedDecorators() {
        PriceCalculator calc = new BasePriceCalculator(new BigDecimal("100.00"));
        calc = new DiscountDecorator(calc, new BigDecimal("0.10"));
        calc = new TaxDecorator(calc, new BigDecimal("0.08"));
        calc = new ShippingDecorator(calc, new BigDecimal("9.99"));
        BigDecimal result = calc.calculate(new BigDecimal("100.00"));
        // 100 - 10% = 90, +8% tax = 97.20, +9.99 shipping = 107.19
        assertEquals(new BigDecimal("107.19"), result);
    }

    @Test
    void describeTrailReflectsAllDecorators() {
        PriceCalculator calc = new ShippingDecorator(
                new TaxDecorator(new BasePriceCalculator(new BigDecimal("50.00")), new BigDecimal("0.08")),
                new BigDecimal("5.00")
        );
        String desc = calc.describe();
        assertTrue(desc.contains("Tax"));
        assertTrue(desc.contains("Shipping"));
    }
}
