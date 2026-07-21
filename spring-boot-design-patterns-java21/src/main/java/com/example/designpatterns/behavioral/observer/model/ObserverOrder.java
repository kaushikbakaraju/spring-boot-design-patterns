package com.example.designpatterns.behavioral.observer.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "observer_orders")
public class ObserverOrder {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String orderId;
    private String customerEmail;
    private String customerPhone;
    private String productName;
    private BigDecimal amount;
    private String status;
    private LocalDateTime createdAt;

    public ObserverOrder() {}
    public ObserverOrder(String customerEmail, String customerPhone, String productName, BigDecimal amount) {
        this.orderId = "ORD-" + java.util.UUID.randomUUID().toString().substring(0,8).toUpperCase();
        this.customerEmail = customerEmail; this.customerPhone = customerPhone;
        this.productName = productName; this.amount = amount; this.status = "PENDING";
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getOrderId() { return orderId; }
    public String getCustomerEmail() { return customerEmail; }
    public String getCustomerPhone() { return customerPhone; }
    public String getProductName() { return productName; }
    public BigDecimal getAmount() { return amount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
