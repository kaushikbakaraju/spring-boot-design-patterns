package com.example.designpatterns.behavioral.chainofresponsibility.controller;

import com.example.designpatterns.behavioral.chainofresponsibility.dto.ExpenseSubmitRequest;
import com.example.designpatterns.behavioral.chainofresponsibility.model.ExpenseRequest;
import com.example.designpatterns.behavioral.chainofresponsibility.service.ExpenseApprovalService;
import com.example.designpatterns.common.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/chain-of-responsibility/expenses")
@Tag(name = "Chain of Responsibility - Expense Approval", description = "Expense approval chain (Manager->Director->VP) using Chain of Responsibility")
public class ExpenseController {
    private final ExpenseApprovalService service;
    public ExpenseController(ExpenseApprovalService service) { this.service = service; }

    @PostMapping
    @Operation(summary = "Submit expense (routed through approval chain automatically)")
    public ResponseEntity<ApiResponse<ExpenseRequest>> submit(@Valid @RequestBody ExpenseSubmitRequest req) {
        ExpenseRequest expense = new ExpenseRequest(req.getRequesterName(), req.getRequesterDepartment(), req.getAmount(), req.getPurpose());
        return ResponseEntity.ok(ApiResponse.ok("Expense processed", service.submit(expense)));
    }

    @GetMapping
    @Operation(summary = "List all expense requests")
    public ResponseEntity<ApiResponse<List<ExpenseRequest>>> listAll() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll()));
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Filter expenses by status (PENDING, APPROVED, REJECTED)")
    public ResponseEntity<ApiResponse<List<ExpenseRequest>>> byStatus(@PathVariable String status) {
        return ResponseEntity.ok(ApiResponse.ok(service.findByStatus(status.toUpperCase())));
    }
}
