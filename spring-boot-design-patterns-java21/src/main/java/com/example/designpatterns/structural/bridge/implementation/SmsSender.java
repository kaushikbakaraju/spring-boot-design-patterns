package com.example.designpatterns.structural.bridge.implementation;

public class SmsSender implements MessageSender {
    @Override
    public void send(String recipient, String subject, String body) {
        System.out.printf("[SMS] To: %s | %s: %s%n", recipient, subject, body.length() > 160 ? body.substring(0,160) : body);
    }
    @Override
    public String getChannelName() { return "SMS"; }
}
