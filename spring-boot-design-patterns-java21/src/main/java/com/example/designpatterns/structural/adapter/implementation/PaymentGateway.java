package com.example.designpatterns.structural.adapter.implementation;

import java.math.BigDecimal;

/**
 * Target interface — our system's expected payment contract.
 */
public interface PaymentGateway {
    PaymentResult charge(String customerId, BigDecimal amount, String paymentToken);
    PaymentResult refund(String transactionId, BigDecimal amount);
}
