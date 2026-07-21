package com.example.designpatterns.behavioral.state.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "lifecycle_orders")
public class LifecycleOrder {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String orderId;
    private String customerName;
    private String productName;
    private BigDecimal amount;
    private String currentState;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public LifecycleOrder() {}
    public LifecycleOrder(String customerName, String productName, BigDecimal amount) {
        this.orderId = "LC-" + java.util.UUID.randomUUID().toString().substring(0,8).toUpperCase();
        this.customerName = customerName; this.productName = productName; this.amount = amount;
        this.currentState = "PENDING"; this.createdAt = LocalDateTime.now(); this.updatedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public String getProductName() { return productName; }
    public BigDecimal getAmount() { return amount; }
    public String getCurrentState() { return currentState; }
    public void setCurrentState(String currentState) { this.currentState = currentState; this.updatedAt = LocalDateTime.now(); }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
