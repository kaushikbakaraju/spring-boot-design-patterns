package com.example.designpatterns.structural.bridge.implementation;

public abstract class Notification {
    protected final MessageSender sender;

    protected Notification(MessageSender sender) {
        this.sender = sender;
    }

    public abstract String send(String recipient, String payload);
    public abstract String getMessageType();
}
