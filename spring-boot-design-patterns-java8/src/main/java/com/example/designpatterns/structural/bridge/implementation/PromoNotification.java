package com.example.designpatterns.structural.bridge.implementation;

public class PromoNotification extends Notification {
    public PromoNotification(MessageSender sender) { super(sender); }

    @Override
    public String send(String recipient, String payload) {
        String subject = "Special Offer Just for You!";
        String body = "Promotion: " + payload + " | Use code PROMO2024";
        sender.send(recipient, subject, body);
        return String.format("PromoNotification via %s to %s", sender.getChannelName(), recipient);
    }

    @Override
    public String getMessageType() { return "PROMO"; }
}
