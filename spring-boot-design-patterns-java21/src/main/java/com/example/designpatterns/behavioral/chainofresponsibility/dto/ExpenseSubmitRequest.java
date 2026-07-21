package com.example.designpatterns.behavioral.chainofresponsibility.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class ExpenseSubmitRequest {
    @NotBlank private String requesterName;
    @NotBlank private String requesterDepartment;
    @NotNull @DecimalMin("0.01") private BigDecimal amount;
    @NotBlank private String purpose;

    public ExpenseSubmitRequest() {}
    public String getRequesterName() { return requesterName; }
    public void setRequesterName(String requesterName) { this.requesterName = requesterName; }
    public String getRequesterDepartment() { return requesterDepartment; }
    public void setRequesterDepartment(String requesterDepartment) { this.requesterDepartment = requesterDepartment; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }
}
