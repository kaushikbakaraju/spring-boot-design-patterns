package com.example.designpatterns.structural.facade.service;

import org.springframework.stereotype.Component;

@Component
public class NotificationSubsystem {
    public void sendConfirmation(String email, String orderId) {
        System.out.printf("[NOTIFICATION] Order %s confirmed. Email sent to: %s%n", orderId, email);
    }
}
