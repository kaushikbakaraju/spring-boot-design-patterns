package com.example.designpatterns.structural.adapter;

import com.example.designpatterns.structural.adapter.implementation.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class AdapterTest {

    private final PaymentGateway gateway = new LegacyPaymentAdapter(new LegacyPaymentGateway());

    @Test
    void adapterTranslatesLegacyChargeResponse() {
        PaymentResult result = gateway.charge("CUST-001", new BigDecimal("100.00"), "tok_test");
        assertTrue(result.isSuccess());
        assertNotNull(result.getTransactionId());
        assertTrue(result.getTransactionId().startsWith("TXN"));
        assertNotNull(result.getAuthorizationCode());
    }

    @Test
    void adapterTranslatesLegacyRefundResponse() {
        PaymentResult refund = gateway.refund("TXN123", new BigDecimal("50.00"));
        assertTrue(refund.isSuccess());
        assertEquals(new BigDecimal("50.00"), refund.getAmount());
    }

    @Test
    void adapterHidesLegacyInterface() {
        assertInstanceOf(PaymentGateway.class, gateway);
        assertInstanceOf(LegacyPaymentAdapter.class, gateway);
    }
}
