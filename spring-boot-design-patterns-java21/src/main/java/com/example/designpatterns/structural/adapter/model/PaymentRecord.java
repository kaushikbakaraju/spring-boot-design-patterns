package com.example.designpatterns.structural.adapter.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payment_records")
public class PaymentRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerId;
    private String transactionId;
    private String authorizationCode;
    private BigDecimal amount;
    private String status;
    private String type;
    private String gatewayType;
    private LocalDateTime processedAt;

    public PaymentRecord() {}

    public PaymentRecord(String customerId, String transactionId, String authorizationCode,
                         BigDecimal amount, String status, String type, String gatewayType) {
        this.customerId = customerId;
        this.transactionId = transactionId;
        this.authorizationCode = authorizationCode;
        this.amount = amount;
        this.status = status;
        this.type = type;
        this.gatewayType = gatewayType;
        this.processedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getCustomerId() { return customerId; }
    public String getTransactionId() { return transactionId; }
    public String getAuthorizationCode() { return authorizationCode; }
    public BigDecimal getAmount() { return amount; }
    public String getStatus() { return status; }
    public String getType() { return type; }
    public String getGatewayType() { return gatewayType; }
    public LocalDateTime getProcessedAt() { return processedAt; }
}
