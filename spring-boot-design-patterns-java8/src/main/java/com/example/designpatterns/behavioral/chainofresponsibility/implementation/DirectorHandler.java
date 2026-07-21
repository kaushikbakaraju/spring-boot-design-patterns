package com.example.designpatterns.behavioral.chainofresponsibility.implementation;

import com.example.designpatterns.behavioral.chainofresponsibility.model.ExpenseRequest;
import java.math.BigDecimal;

public class DirectorHandler extends ApprovalHandler {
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
    @Override protected BigDecimal getApprovalLimit() { return new BigDecimal("10000"); }
    @Override protected String getHandlerName() { return "Director"; }
    @Override protected String getLevel() { return "DIRECTOR"; }
}
