package com.example.designpatterns.structural.bridge.controller;

import com.example.designpatterns.common.response.ApiResponse;
import com.example.designpatterns.structural.bridge.dto.BridgeNotificationRequest;
import com.example.designpatterns.structural.bridge.model.NotificationLog;
import com.example.designpatterns.structural.bridge.service.NotificationBridgeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/bridge/notifications")
@Tag(name = "Bridge - Notification Channels", description = "Notification type/channel bridge using Bridge pattern")
public class NotificationBridgeController {

    private final NotificationBridgeService service;

    public NotificationBridgeController(NotificationBridgeService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(summary = "Send notification via any combination of type (ALERT/PROMO) and channel (EMAIL/SMS)")
    public ResponseEntity<ApiResponse<NotificationLog>> send(@Valid @RequestBody BridgeNotificationRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Notification sent", service.sendNotification(request)));
    }

    @GetMapping
    @Operation(summary = "List all notification logs")
    public ResponseEntity<ApiResponse<List<NotificationLog>>> listAll() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll()));
    }

    @GetMapping("/channel/{channel}")
    @Operation(summary = "Filter by channel (EMAIL, SMS)")
    public ResponseEntity<ApiResponse<List<NotificationLog>>> byChannel(@PathVariable String channel) {
        return ResponseEntity.ok(ApiResponse.ok(service.findByChannel(channel)));
    }

    @GetMapping("/type/{type}")
    @Operation(summary = "Filter by message type (ALERT, PROMO)")
    public ResponseEntity<ApiResponse<List<NotificationLog>>> byType(@PathVariable String type) {
        return ResponseEntity.ok(ApiResponse.ok(service.findByType(type)));
    }
}
