package com.example.designpatterns.behavioral.chainofresponsibility.implementation;

import com.example.designpatterns.behavioral.chainofresponsibility.model.ExpenseRequest;
import java.math.BigDecimal;

public class VpHandler extends ApprovalHandler {
    @Override
    public void handle(ExpenseRequest request) {
        if (request.getAmount().compareTo(getApprovalLimit()) <= 0) {
            approveRequest(request);
        } else if (next != null) {
            next.handle(request);
        } else {
            request.setStatus("REQUIRES_BOARD"); request.setApprovedBy("VP"); request.setApprovalLevel("VP");
        }
    }
    @Override protected BigDecimal getApprovalLimit() { return new BigDecimal("50000"); }
    @Override protected String getHandlerName() { return "VP"; }
    @Override protected String getLevel() { return "VP"; }
}
