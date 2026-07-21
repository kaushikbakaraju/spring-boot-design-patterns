package com.example.designpatterns.behavioral.mediator.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "chat_rooms")
public class ChatRoom {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String topic;
    private LocalDateTime createdAt;

    public ChatRoom() {}
    public ChatRoom(String name, String topic) { this.name = name; this.topic = topic; this.createdAt = LocalDateTime.now(); }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getTopic() { return topic; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
