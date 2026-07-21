package com.example.designpatterns.creational.factorymethod;

import com.example.designpatterns.creational.factorymethod.implementation.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ShippingServiceTest {

    @Test
    void factoryCreatesFedEx() {
        ShippingProvider p = ShippingProviderFactory.create("FEDEX");
        assertInstanceOf(FedExProvider.class, p);
        assertEquals("FedEx", p.getProviderName());
        assertTrue(p.generateTrackingNumber().startsWith("FDX-"));
    }

    @Test
    void factoryCreatesUps() {
        ShippingProvider p = ShippingProviderFactory.create("UPS");
        assertInstanceOf(UpsProvider.class, p);
        assertTrue(p.generateTrackingNumber().startsWith("UPS-"));
    }

    @Test
    void factoryCreatesDhl() {
        ShippingProvider p = ShippingProviderFactory.create("DHL");
        assertInstanceOf(DhlProvider.class, p);
        assertEquals(5, p.estimatedDeliveryDays());
    }

    @Test
    void factoryIsCaseInsensitive() {
        ShippingProvider p = ShippingProviderFactory.create("fedex");
        assertEquals("FedEx", p.getProviderName());
    }

    @Test
    void factoryThrowsForUnknown() {
        assertThrows(IllegalArgumentException.class, () -> ShippingProviderFactory.create("UNKNOWN"));
    }

    @Test
    void fedExCostCalculation() {
        ShippingProvider p = ShippingProviderFactory.create("FEDEX");
        BigDecimal cost = p.calculateCost(new BigDecimal("2.0"));
        // 8.50 + (2.0 * 2.20) = 12.90
        assertEquals(0, new BigDecimal("12.90").compareTo(cost));
    }
}
