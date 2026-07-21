package com.example.designpatterns.behavioral.observer.controller;

import com.example.designpatterns.behavioral.observer.model.ObserverOrder;
import com.example.designpatterns.behavioral.observer.model.OrderEvent;
import com.example.designpatterns.behavioral.observer.service.OrderStatusPublisher;
import com.example.designpatterns.common.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/observer/orders")
@Tag(name = "Observer - Order Status", description = "Order status notifications using Observer pattern")
public class OrderStatusController {
    private final OrderStatusPublisher publisher;
    public OrderStatusController(OrderStatusPublisher publisher) { this.publisher = publisher; }

    @PostMapping
    @Operation(summary = "Create order (notifies all observers)")
    public ResponseEntity<ApiResponse<ObserverOrder>> create(@RequestBody ObserverOrder order) {
        return ResponseEntity.ok(ApiResponse.ok("Order created, observers notified", publisher.createOrder(order)));
    }

    @PutMapping("/{orderId}/status")
    @Operation(summary = "Change order status (notifies all observers)")
    public ResponseEntity<ApiResponse<ObserverOrder>> updateStatus(@PathVariable String orderId, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(ApiResponse.ok("Status updated, observers notified", publisher.updateStatus(orderId, body.get("status"))));
    }

    @GetMapping
    @Operation(summary = "List all orders")
    public ResponseEntity<ApiResponse<List<ObserverOrder>>> listAll() {
        return ResponseEntity.ok(ApiResponse.ok(publisher.findAll()));
    }

    @GetMapping("/{orderId}/events")
    @Operation(summary = "View all status change events for an order")
    public ResponseEntity<ApiResponse<List<OrderEvent>>> events(@PathVariable String orderId) {
        return ResponseEntity.ok(ApiResponse.ok(publisher.getEvents(orderId)));
    }

    @GetMapping("/observers")
    @Operation(summary = "List all registered observers")
    public ResponseEntity<ApiResponse<List<String>>> observers() {
        return ResponseEntity.ok(ApiResponse.ok(publisher.getObserverNames()));
    }
}
