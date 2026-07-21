package com.example.designpatterns.structural.bridge.implementation;

public class AlertNotification extends Notification {
    public AlertNotification(MessageSender sender) { super(sender); }

    @Override
    public String send(String recipient, String payload) {
        String subject = "[ALERT] System Notification";
        String body = "URGENT: " + payload;
        sender.send(recipient, subject, body);
        return String.format("AlertNotification via %s to %s", sender.getChannelName(), recipient);
    }

    @Override
    public String getMessageType() { return "ALERT"; }
}
