package com.example.designpatterns.structural.facade.dto;

import java.math.BigDecimal;

public class CheckoutResult {
    private final boolean success;
    private final String orderId;
    private final BigDecimal amount;
    private final String message;

    private CheckoutResult(boolean success, String orderId, BigDecimal amount, String message) {
        this.success = success; this.orderId = orderId; this.amount = amount; this.message = message;
    }

    public static CheckoutResult success(String orderId, BigDecimal amount) {
        return new CheckoutResult(true, orderId, amount, "Checkout completed successfully");
    }

    public static CheckoutResult failure(String message) {
        return new CheckoutResult(false, null, null, message);
    }

    public boolean isSuccess() { return success; }
    public String getOrderId() { return orderId; }
    public BigDecimal getAmount() { return amount; }
    public String getMessage() { return message; }
}
