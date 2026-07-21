package com.example.designpatterns.structural.bridge.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bridge_notification_logs")
public class NotificationLog {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String messageType;
    private String channel;
    private String recipient;
    private String payload;
    private String result;
    private LocalDateTime sentAt;

    public NotificationLog() {}
    public NotificationLog(String messageType, String channel, String recipient, String payload, String result) {
        this.messageType = messageType; this.channel = channel; this.recipient = recipient;
        this.payload = payload; this.result = result; this.sentAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getMessageType() { return messageType; }
    public String getChannel() { return channel; }
    public String getRecipient() { return recipient; }
    public String getPayload() { return payload; }
    public String getResult() { return result; }
    public LocalDateTime getSentAt() { return sentAt; }
}
