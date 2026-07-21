package com.example.designpatterns.behavioral.state.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "order_state_history")
public class OrderStateHistory {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String orderId;
    private String fromState;
    private String toState;
    private String transition;
    private LocalDateTime transitionedAt;

    public OrderStateHistory() {}
    public OrderStateHistory(String orderId, String fromState, String toState, String transition) {
        this.orderId = orderId; this.fromState = fromState; this.toState = toState;
        this.transition = transition; this.transitionedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getOrderId() { return orderId; }
    public String getFromState() { return fromState; }
    public String getToState() { return toState; }
    public String getTransition() { return transition; }
    public LocalDateTime getTransitionedAt() { return transitionedAt; }
}
