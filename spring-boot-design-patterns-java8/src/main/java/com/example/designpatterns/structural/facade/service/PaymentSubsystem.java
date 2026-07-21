package com.example.designpatterns.structural.facade.service;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class PaymentSubsystem {
    public boolean processPayment(String paymentToken, BigDecimal amount) {
        return paymentToken != null && !paymentToken.startsWith("tok_fail");
    }
}
