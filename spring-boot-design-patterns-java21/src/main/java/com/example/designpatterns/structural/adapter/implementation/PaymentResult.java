package com.example.designpatterns.structural.adapter.implementation;

import java.math.BigDecimal;
import java.time.Instant;

public class PaymentResult {
    private final boolean success;
    private final String transactionId;
    private final String authorizationCode;
    private final BigDecimal amount;
    private final String message;
    private final Instant processedAt;

    public PaymentResult(boolean success, String transactionId, String authorizationCode, BigDecimal amount, String message) {
        this.success = success;
        this.transactionId = transactionId;
        this.authorizationCode = authorizationCode;
        this.amount = amount;
        this.message = message;
        this.processedAt = Instant.now();
    }

    public boolean isSuccess() { return success; }
    public String getTransactionId() { return transactionId; }
    public String getAuthorizationCode() { return authorizationCode; }
    public BigDecimal getAmount() { return amount; }
    public String getMessage() { return message; }
    public Instant getProcessedAt() { return processedAt; }
}
