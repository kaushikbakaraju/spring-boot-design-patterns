package com.example.designpatterns.creational.abstractfactory.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "abstract_factory_notification_logs")
public class NotificationLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String region;
    private String componentType;
    private String recipient;
    private String message;
    private String renderedOutput;
    private LocalDateTime sentAt;

    public NotificationLog() {}

    public NotificationLog(String region, String componentType, String recipient, String message, String renderedOutput) {
        this.region = region;
        this.componentType = componentType;
        this.recipient = recipient;
        this.message = message;
        this.renderedOutput = renderedOutput;
        this.sentAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getRegion() { return region; }
    public String getComponentType() { return componentType; }
    public String getRecipient() { return recipient; }
    public String getMessage() { return message; }
    public String getRenderedOutput() { return renderedOutput; }
    public LocalDateTime getSentAt() { return sentAt; }
}
