package com.example.designpatterns.structural.decorator.controller;

import com.example.designpatterns.common.response.ApiResponse;
import com.example.designpatterns.structural.decorator.dto.PriceRequest;
import com.example.designpatterns.structural.decorator.model.PricedOrder;
import com.example.designpatterns.structural.decorator.service.PricingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/decorator/pricing")
@Tag(name = "Decorator - Order Pricing", description = "Dynamic price decorators (tax, discount, shipping) using Decorator pattern")
public class PricingController {
    private final PricingService service;
    public PricingController(PricingService service) { this.service = service; }

    @PostMapping("/calculate")
    @Operation(summary = "Calculate price by stacking tax, discount, and shipping decorators")
    public ResponseEntity<ApiResponse<PricedOrder>> calculate(@Valid @RequestBody PriceRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Price calculated", service.calculateAndSave(request)));
    }

    @GetMapping
    @Operation(summary = "List all priced orders")
    public ResponseEntity<ApiResponse<List<PricedOrder>>> listAll() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll()));
    }
}
