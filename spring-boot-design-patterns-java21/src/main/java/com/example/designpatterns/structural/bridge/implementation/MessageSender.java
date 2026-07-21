package com.example.designpatterns.structural.bridge.implementation;

public interface MessageSender {
    void send(String recipient, String subject, String body);
    String getChannelName();
}
