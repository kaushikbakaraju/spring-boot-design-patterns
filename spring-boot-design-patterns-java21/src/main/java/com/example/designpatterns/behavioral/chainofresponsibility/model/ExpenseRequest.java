package com.example.designpatterns.behavioral.chainofresponsibility.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "expense_requests")
public class ExpenseRequest {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String requesterName;
    private String requesterDepartment;
    private BigDecimal amount;
    private String purpose;
    private String approvedBy;
    private String status;
    private String approvalLevel;
    private LocalDateTime submittedAt;
    private LocalDateTime processedAt;

    public ExpenseRequest() {}
    public ExpenseRequest(String requesterName, String department, BigDecimal amount, String purpose) {
        this.requesterName = requesterName; this.requesterDepartment = department;
        this.amount = amount; this.purpose = purpose; this.status = "PENDING";
        this.submittedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getRequesterName() { return requesterName; }
    public String getRequesterDepartment() { return requesterDepartment; }
    public BigDecimal getAmount() { return amount; }
    public String getPurpose() { return purpose; }
    public String getApprovedBy() { return approvedBy; }
    public void setApprovedBy(String approvedBy) { this.approvedBy = approvedBy; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getApprovalLevel() { return approvalLevel; }
    public void setApprovalLevel(String approvalLevel) { this.approvalLevel = approvalLevel; }
    public LocalDateTime getSubmittedAt() { return submittedAt; }
    public LocalDateTime getProcessedAt() { return processedAt; }
    public void setProcessedAt(LocalDateTime processedAt) { this.processedAt = processedAt; }
}
