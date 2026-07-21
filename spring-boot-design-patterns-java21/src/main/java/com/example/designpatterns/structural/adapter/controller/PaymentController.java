package com.example.designpatterns.structural.adapter.controller;

import com.example.designpatterns.common.response.ApiResponse;
import com.example.designpatterns.structural.adapter.dto.PaymentRequest;
import com.example.designpatterns.structural.adapter.model.PaymentRecord;
import com.example.designpatterns.structural.adapter.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/adapter/payments")
@Tag(name = "Adapter - Payment Gateway", description = "Legacy payment gateway adaptation using Adapter pattern")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping("/charge")
    @Operation(summary = "Charge via the adapted legacy gateway")
    public ResponseEntity<ApiResponse<PaymentRecord>> charge(@Valid @RequestBody PaymentRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Payment processed", service.charge(request)));
    }

    @PostMapping("/{txnId}/refund")
    @Operation(summary = "Refund a transaction via the adapted gateway")
    public ResponseEntity<ApiResponse<PaymentRecord>> refund(
            @PathVariable String txnId,
            @RequestBody Map<String, BigDecimal> body) {
        return ResponseEntity.ok(ApiResponse.ok("Refund processed", service.refund(txnId, body.get("amount"))));
    }

    @GetMapping
    @Operation(summary = "List all payment records")
    public ResponseEntity<ApiResponse<List<PaymentRecord>>> listAll() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll()));
    }

    @GetMapping("/customer/{customerId}")
    @Operation(summary = "Get payments by customer ID")
    public ResponseEntity<ApiResponse<List<PaymentRecord>>> byCustomer(@PathVariable String customerId) {
        return ResponseEntity.ok(ApiResponse.ok(service.findByCustomer(customerId)));
    }
}
