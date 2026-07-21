package com.example.designpatterns.structural.facade.controller;

import com.example.designpatterns.common.response.ApiResponse;
import com.example.designpatterns.structural.facade.dto.CheckoutRequest;
import com.example.designpatterns.structural.facade.dto.CheckoutResult;
import com.example.designpatterns.structural.facade.service.CheckoutFacade;
import com.example.designpatterns.structural.facade.service.InventorySubsystem;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.Map;

@RestController
@RequestMapping("/api/facade/checkout")
@Tag(name = "Facade - Checkout", description = "Simplified checkout facade coordinating inventory, payment, orders, and notifications")
public class CheckoutController {
    private final CheckoutFacade facade;
    private final InventorySubsystem inventory;

    public CheckoutController(CheckoutFacade facade, InventorySubsystem inventory) {
        this.facade = facade; this.inventory = inventory;
    }

    @PostMapping
    @Operation(summary = "Complete checkout via one facade call (internally coordinates 4 subsystems)")
    public ResponseEntity<ApiResponse<CheckoutResult>> checkout(@Valid @RequestBody CheckoutRequest request) {
        CheckoutResult result = facade.checkout(request);
        return ResponseEntity.ok(result.isSuccess() ? ApiResponse.ok("Checkout successful", result) : ApiResponse.error(result.getMessage()));
    }

    @GetMapping("/inventory")
    @Operation(summary = "View current inventory (subsystem exposed for demo)")
    public ResponseEntity<ApiResponse<Map<String, Integer>>> inventory() {
        return ResponseEntity.ok(ApiResponse.ok(inventory.getStock()));
    }
}
