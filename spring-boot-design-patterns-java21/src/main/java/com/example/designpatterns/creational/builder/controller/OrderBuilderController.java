package com.example.designpatterns.creational.builder.controller;

import com.example.designpatterns.common.response.ApiResponse;
import com.example.designpatterns.creational.builder.dto.OrderRequest;
import com.example.designpatterns.creational.builder.model.CustomerOrder;
import com.example.designpatterns.creational.builder.service.OrderBuilderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/builder/orders")
@Tag(name = "Builder - Customer Orders", description = "Customer order construction using Builder pattern")
public class OrderBuilderController {

    private final OrderBuilderService service;

    public OrderBuilderController(OrderBuilderService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Build and place a customer order using the Builder")
    public ResponseEntity<ApiResponse<CustomerOrder>> buildOrder(@Valid @RequestBody OrderRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Order created", service.buildOrder(request)));
    }

    @GetMapping
    @Operation(summary = "List all customer orders")
    public ResponseEntity<ApiResponse<List<CustomerOrder>>> listAll() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll()));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get order by ID")
    public ResponseEntity<ApiResponse<CustomerOrder>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(service.findById(id)));
    }

    @GetMapping("/customer/{email}")
    @Operation(summary = "Get orders by customer email")
    public ResponseEntity<ApiResponse<List<CustomerOrder>>> byEmail(@PathVariable String email) {
        return ResponseEntity.ok(ApiResponse.ok(service.findByEmail(email)));
    }
}
