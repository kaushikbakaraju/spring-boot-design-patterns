package com.example.designpatterns.creational.abstractfactory.dto;

import jakarta.validation.constraints.NotBlank;

public class NotificationRequest {

    @NotBlank(message = "Region is required (US, EU)")
    private String region;

    @NotBlank(message = "Component type is required (EMAIL, SMS)")
    private String componentType;

    @NotBlank(message = "Recipient is required")
    private String recipient;

    @NotBlank(message = "Message is required")
    private String message;

    public NotificationRequest() {}

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public String getComponentType() { return componentType; }
    public void setComponentType(String componentType) { this.componentType = componentType; }
    public String getRecipient() { return recipient; }
    public void setRecipient(String recipient) { this.recipient = recipient; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
