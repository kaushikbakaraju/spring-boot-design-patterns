package com.example.designpatterns.structural.bridge.dto;

import jakarta.validation.constraints.NotBlank;

public class BridgeNotificationRequest {
    @NotBlank private String messageType;
    @NotBlank private String channel;
    @NotBlank private String recipient;
    @NotBlank private String payload;

    public BridgeNotificationRequest() {}
    public String getMessageType() { return messageType; }
    public void setMessageType(String messageType) { this.messageType = messageType; }
    public String getChannel() { return channel; }
    public void setChannel(String channel) { this.channel = channel; }
    public String getRecipient() { return recipient; }
    public void setRecipient(String recipient) { this.recipient = recipient; }
    public String getPayload() { return payload; }
    public void setPayload(String payload) { this.payload = payload; }
}
