package com.example.designpatterns.creational.abstractfactory.controller;

import com.example.designpatterns.common.response.ApiResponse;
import com.example.designpatterns.creational.abstractfactory.dto.NotificationRequest;
import com.example.designpatterns.creational.abstractfactory.model.NotificationLog;
import com.example.designpatterns.creational.abstractfactory.service.RegionalNotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/abstract-factory/notifications")
@Tag(name = "Abstract Factory - Regional Notifications", description = "Regional notification component factory using Abstract Factory pattern")
public class RegionalNotificationController {

    private final RegionalNotificationService service;

    public RegionalNotificationController(RegionalNotificationService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Send a notification using the regional factory")
    public ResponseEntity<ApiResponse<NotificationLog>> send(@Valid @RequestBody NotificationRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Notification sent", service.send(request)));
    }

    @GetMapping
    @Operation(summary = "List all notification logs")
    public ResponseEntity<ApiResponse<List<NotificationLog>>> listAll() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll()));
    }

    @GetMapping("/region/{region}")
    @Operation(summary = "List notifications by region (US, EU)")
    public ResponseEntity<ApiResponse<List<NotificationLog>>> byRegion(@PathVariable String region) {
        return ResponseEntity.ok(ApiResponse.ok(service.findByRegion(region)));
    }

    @GetMapping("/regions")
    @Operation(summary = "List available regions")
    public ResponseEntity<ApiResponse<List<String>>> regions() {
        return ResponseEntity.ok(ApiResponse.ok(service.availableRegions()));
    }
}
