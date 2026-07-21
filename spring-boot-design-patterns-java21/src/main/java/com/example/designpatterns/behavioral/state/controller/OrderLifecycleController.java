package com.example.designpatterns.behavioral.state.controller;

import com.example.designpatterns.behavioral.state.model.LifecycleOrder;
import com.example.designpatterns.behavioral.state.model.OrderStateHistory;
import com.example.designpatterns.behavioral.state.service.OrderLifecycleService;
import com.example.designpatterns.common.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/state/orders")
@Tag(name = "State - Order Lifecycle", description = "Order state machine (PENDING->CONFIRMED->PROCESSING->SHIPPED->DELIVERED) using State pattern")
public class OrderLifecycleController {
    private final OrderLifecycleService service;
    public OrderLifecycleController(OrderLifecycleService service) { this.service = service; }

    @PostMapping
    @Operation(summary = "Create a new order (starts in PENDING state)")
    public ResponseEntity<ApiResponse<LifecycleOrder>> create(@RequestBody Map<String, String> body) {
        return ResponseEntity.ok(ApiResponse.ok("Order created", service.createOrder(body.get("customerName"), body.get("productName"), new BigDecimal(body.get("amount")))));
    }

    @PostMapping("/{orderId}/transition/{action}")
    @Operation(summary = "Trigger a state transition (confirm, process, ship, deliver, cancel)")
    public ResponseEntity<ApiResponse<LifecycleOrder>> transition(@PathVariable String orderId, @PathVariable String action) {
        return ResponseEntity.ok(ApiResponse.ok("Transition applied", service.transition(orderId, action)));
    }

    @GetMapping
    @Operation(summary = "List all orders")
    public ResponseEntity<ApiResponse<List<LifecycleOrder>>> listAll() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll()));
    }

    @GetMapping("/{orderId}")
    @Operation(summary = "Get order current state")
    public ResponseEntity<ApiResponse<LifecycleOrder>> getById(@PathVariable String orderId) {
        return ResponseEntity.ok(ApiResponse.ok(service.findByOrderId(orderId)));
    }

    @GetMapping("/{orderId}/history")
    @Operation(summary = "View full state transition history")
    public ResponseEntity<ApiResponse<List<OrderStateHistory>>> history(@PathVariable String orderId) {
        return ResponseEntity.ok(ApiResponse.ok(service.getHistory(orderId)));
    }
}
