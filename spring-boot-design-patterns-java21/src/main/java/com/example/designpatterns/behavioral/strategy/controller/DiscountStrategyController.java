package com.example.designpatterns.behavioral.strategy.controller;

import com.example.designpatterns.behavioral.strategy.dto.PurchaseRequest;
import com.example.designpatterns.behavioral.strategy.model.PurchaseOrder;
import com.example.designpatterns.behavioral.strategy.service.DiscountService;
import com.example.designpatterns.common.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/strategy/discount")
@Tag(name = "Strategy - Discount Calculation", description = "Interchangeable discount strategies using Strategy pattern")
public class DiscountStrategyController {
    private final DiscountService service;
    public DiscountStrategyController(DiscountService service) { this.service = service; }

    @PostMapping("/purchase")
    @Operation(summary = "Purchase with a chosen discount strategy (FLAT, PERCENTAGE, LOYALTY)")
    public ResponseEntity<ApiResponse<PurchaseOrder>> purchase(@Valid @RequestBody PurchaseRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Purchase completed", service.purchase(request)));
    }

    @GetMapping
    @Operation(summary = "List all purchases")
    public ResponseEntity<ApiResponse<List<PurchaseOrder>>> listAll() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll()));
    }

    @GetMapping("/strategies")
    @Operation(summary = "List available discount strategies")
    public ResponseEntity<ApiResponse<List<String>>> strategies() {
        return ResponseEntity.ok(ApiResponse.ok(Arrays.asList("FLAT", "PERCENTAGE", "LOYALTY")));
    }
}
