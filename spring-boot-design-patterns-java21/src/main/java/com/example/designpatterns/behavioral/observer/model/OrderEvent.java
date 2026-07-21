package com.example.designpatterns.behavioral.observer.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "order_events")
public class OrderEvent {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String orderId;
    private String previousStatus;
    private String newStatus;
    private LocalDateTime occurredAt;

    public OrderEvent() {}
    public OrderEvent(String orderId, String previousStatus, String newStatus) {
        this.orderId = orderId; this.previousStatus = previousStatus; this.newStatus = newStatus;
        this.occurredAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getOrderId() { return orderId; }
    public String getPreviousStatus() { return previousStatus; }
    public String getNewStatus() { return newStatus; }
    public LocalDateTime getOccurredAt() { return occurredAt; }
}
