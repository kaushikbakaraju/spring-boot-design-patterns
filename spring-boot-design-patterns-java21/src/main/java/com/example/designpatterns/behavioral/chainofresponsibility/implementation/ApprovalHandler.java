package com.example.designpatterns.behavioral.chainofresponsibility.implementation;

import com.example.designpatterns.behavioral.chainofresponsibility.model.ExpenseRequest;
import java.math.BigDecimal;

public abstract class ApprovalHandler {
    protected ApprovalHandler next;

    public ApprovalHandler setNext(ApprovalHandler next) {
        this.next = next;
        return next;
    }

    public abstract void handle(ExpenseRequest request);

    protected abstract BigDecimal getApprovalLimit();
    protected abstract String getHandlerName();
    protected abstract String getLevel();

    protected void approveRequest(ExpenseRequest request) {
        request.setStatus("APPROVED");
        request.setApprovedBy(getHandlerName());
        request.setApprovalLevel(getLevel());
        request.setProcessedAt(java.time.LocalDateTime.now());
    }
}
