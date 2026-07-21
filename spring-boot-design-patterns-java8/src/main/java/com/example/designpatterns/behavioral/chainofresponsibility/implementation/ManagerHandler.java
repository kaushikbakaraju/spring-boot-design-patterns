package com.example.designpatterns.behavioral.chainofresponsibility.implementation;

import com.example.designpatterns.behavioral.chainofresponsibility.model.ExpenseRequest;
import java.math.BigDecimal;

public class ManagerHandler extends ApprovalHandler {
    @Override
    public void handle(ExpenseRequest request) {
        if (request.getAmount().compareTo(getApprovalLimit()) <= 0) {
            approveRequest(request);
        } else if (next != null) {
            next.handle(request);
        } else {
            request.setStatus("REJECTED"); request.setApprovedBy("NONE");
        }
    }
    @Override protected BigDecimal getApprovalLimit() { return new BigDecimal("1000"); }
    @Override protected String getHandlerName() { return "Manager"; }
    @Override protected String getLevel() { return "MANAGER"; }
}
