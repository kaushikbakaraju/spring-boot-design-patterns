package com.example.designpatterns.creational.factorymethod.controller;

import com.example.designpatterns.common.response.ApiResponse;
import com.example.designpatterns.creational.factorymethod.dto.ShipmentRequest;
import com.example.designpatterns.creational.factorymethod.model.ShipmentOrder;
import com.example.designpatterns.creational.factorymethod.service.ShippingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/factory-method/shipping")
@Tag(name = "Factory Method - Shipping", description = "Shipping provider selection using Factory Method pattern")
public class ShippingController {

    private final ShippingService service;

    public ShippingController(ShippingService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Ship a package using the factory-selected provider")
    public ResponseEntity<ApiResponse<ShipmentOrder>> ship(@Valid @RequestBody ShipmentRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Shipment created", service.ship(request)));
    }

    @GetMapping
    @Operation(summary = "List all shipments")
    public ResponseEntity<ApiResponse<List<ShipmentOrder>>> listAll() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll()));
    }

    @GetMapping("/provider/{type}")
    @Operation(summary = "List shipments by provider type (FEDEX, UPS, DHL)")
    public ResponseEntity<ApiResponse<List<ShipmentOrder>>> byProvider(@PathVariable String type) {
        return ResponseEntity.ok(ApiResponse.ok(service.findByProvider(type)));
    }

    @GetMapping("/track/{trackingNumber}")
    @Operation(summary = "Track a shipment by tracking number")
    public ResponseEntity<ApiResponse<ShipmentOrder>> track(@PathVariable String trackingNumber) {
        return ResponseEntity.ok(ApiResponse.ok(service.findByTracking(trackingNumber)));
    }

    @GetMapping("/providers")
    @Operation(summary = "List all available shipping providers")
    public ResponseEntity<ApiResponse<List<String>>> providers() {
        return ResponseEntity.ok(ApiResponse.ok(service.availableProviders()));
    }
}
