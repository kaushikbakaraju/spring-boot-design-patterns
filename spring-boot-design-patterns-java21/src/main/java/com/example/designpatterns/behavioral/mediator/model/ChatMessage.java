package com.example.designpatterns.behavioral.mediator.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "chat_messages")
public class ChatMessage {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long roomId;
    private String senderUsername;
    private String content;
    private String messageType;
    private LocalDateTime sentAt;

    public ChatMessage() {}
    public ChatMessage(Long roomId, String senderUsername, String content, String messageType) {
        this.roomId = roomId; this.senderUsername = senderUsername;
        this.content = content; this.messageType = messageType; this.sentAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public Long getRoomId() { return roomId; }
    public String getSenderUsername() { return senderUsername; }
    public String getContent() { return content; }
    public String getMessageType() { return messageType; }
    public LocalDateTime getSentAt() { return sentAt; }
}
