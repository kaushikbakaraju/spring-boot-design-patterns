package com.example.designpatterns.structural.bridge.implementation;

public class EmailSender implements MessageSender {
    @Override
    public void send(String recipient, String subject, String body) {
        System.out.printf("[EMAIL] To: %s | Subject: %s | Body: %s%n", recipient, subject, body);
    }
    @Override
    public String getChannelName() { return "EMAIL"; }
}
