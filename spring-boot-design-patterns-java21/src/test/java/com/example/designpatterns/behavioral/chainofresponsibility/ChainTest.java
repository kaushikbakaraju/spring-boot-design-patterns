package com.example.designpatterns.behavioral.chainofresponsibility;

import com.example.designpatterns.behavioral.chainofresponsibility.implementation.*;
import com.example.designpatterns.behavioral.chainofresponsibility.model.ExpenseRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class ChainTest {
    private ApprovalHandler chain;

    @BeforeEach
    void setUp() {
        ManagerHandler manager = new ManagerHandler();
        DirectorHandler director = new DirectorHandler();
        VpHandler vp = new VpHandler();
        manager.setNext(director).setNext(vp);
        chain = manager;
    }

    @Test
    void smallExpenseApprovedByManager() {
        ExpenseRequest req = new ExpenseRequest("Alice", "Eng", new BigDecimal("500"), "Lunch");
        chain.handle(req);
        assertEquals("APPROVED", req.getStatus());
        assertEquals("Manager", req.getApprovedBy());
    }

    @Test
    void mediumExpenseApprovedByDirector() {
        ExpenseRequest req = new ExpenseRequest("Bob", "Sales", new BigDecimal("5000"), "Conference");
        chain.handle(req);
        assertEquals("APPROVED", req.getStatus());
        assertEquals("Director", req.getApprovedBy());
    }

    @Test
    void largeExpenseApprovedByVp() {
        ExpenseRequest req = new ExpenseRequest("Carol", "Marketing", new BigDecimal("25000"), "Campaign");
        chain.handle(req);
        assertEquals("APPROVED", req.getStatus());
        assertEquals("VP", req.getApprovedBy());
    }

    @Test
    void veryLargeExpenseRequiresBoard() {
        ExpenseRequest req = new ExpenseRequest("Dave", "Exec", new BigDecimal("100000"), "Acquisition");
        chain.handle(req);
        assertEquals("REQUIRES_BOARD", req.getStatus());
    }
}
