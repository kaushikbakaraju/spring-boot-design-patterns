package com.example.designpatterns.structural.adapter.implementation;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Adapter — wraps the legacy gateway and exposes the modern PaymentGateway interface.
 * Callers don't know which gateway is underneath.
 */
public class LegacyPaymentAdapter implements PaymentGateway {

    private static final String MERCHANT_ID = "MERCHANT-001";
    private final LegacyPaymentGateway legacyGateway;

    public LegacyPaymentAdapter(LegacyPaymentGateway legacyGateway) {
        this.legacyGateway = legacyGateway;
    }

    @Override
    public PaymentResult charge(String customerId, BigDecimal amount, String paymentToken) {
        Map<String, Object> legacyResp = legacyGateway.processPayment(MERCHANT_ID, amount.doubleValue(), paymentToken);
        boolean approved = "00".equals(legacyResp.get("resp_code"));
        return new PaymentResult(
                approved,
                (String) legacyResp.get("txn_ref"),
                (String) legacyResp.get("auth_no"),
                amount,
                (String) legacyResp.get("resp_msg")
        );
    }

    @Override
    public PaymentResult refund(String transactionId, BigDecimal amount) {
        Map<String, Object> legacyResp = legacyGateway.refund(transactionId, amount.doubleValue());
        boolean ok = "00".equals(legacyResp.get("resp_code"));
        return new PaymentResult(ok, transactionId, null, amount, (String) legacyResp.get("resp_msg"));
    }
}
