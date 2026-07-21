package com.example.designpatterns.behavioral.mediator.dto;

import jakarta.validation.constraints.NotBlank;

public class SendMessageRequest {
    @NotBlank private String senderUsername;
    @NotBlank private String content;
    private String messageType = "TEXT";

    public SendMessageRequest() {}
    public String getSenderUsername() { return senderUsername; }
    public void setSenderUsername(String senderUsername) { this.senderUsername = senderUsername; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getMessageType() { return messageType; }
    public void setMessageType(String messageType) { this.messageType = messageType; }
}
