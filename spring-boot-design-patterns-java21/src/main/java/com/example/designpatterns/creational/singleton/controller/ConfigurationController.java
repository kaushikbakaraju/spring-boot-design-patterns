package com.example.designpatterns.creational.singleton.controller;

import com.example.designpatterns.common.response.ApiResponse;
import com.example.designpatterns.creational.singleton.dto.ConfigRequest;
import com.example.designpatterns.creational.singleton.model.ConfigEntry;
import com.example.designpatterns.creational.singleton.service.ConfigurationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/singleton/config")
@Tag(name = "Singleton - Config Registry", description = "Application configuration registry using Singleton pattern")
public class ConfigurationController {

    private final ConfigurationService service;

    public ConfigurationController(ConfigurationService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "List all config entries from database")
    public ResponseEntity<ApiResponse<List<ConfigEntry>>> listAll() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll()));
    }

    @GetMapping("/{key}")
    @Operation(summary = "Get a single config entry by key")
    public ResponseEntity<ApiResponse<ConfigEntry>> getByKey(@PathVariable String key) {
        return ResponseEntity.ok(ApiResponse.ok(service.findByKey(key)));
    }

    @PutMapping
    @Operation(summary = "Create or update a config entry")
    public ResponseEntity<ApiResponse<ConfigEntry>> upsert(@Valid @RequestBody ConfigRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Config saved", service.upsert(request)));
    }

    @DeleteMapping("/{key}")
    @Operation(summary = "Delete a config entry by key")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable String key) {
        service.delete(key);
        return ResponseEntity.ok(ApiResponse.ok("Config deleted", null));
    }

    @GetMapping("/cache/snapshot")
    @Operation(summary = "View the singleton in-memory cache snapshot")
    public ResponseEntity<ApiResponse<Map<String, String>>> cacheSnapshot() {
        return ResponseEntity.ok(ApiResponse.ok("Singleton cache state", service.getCacheSnapshot()));
    }

    @GetMapping("/cache/{key}")
    @Operation(summary = "Read a value directly from the singleton cache")
    public ResponseEntity<ApiResponse<String>> cacheGet(@PathVariable String key) {
        String value = service.getCacheValue(key);
        if (value == null) {
            return ResponseEntity.ok(ApiResponse.error("Key not found in cache"));
        }
        return ResponseEntity.ok(ApiResponse.ok(value));
    }

    @GetMapping("/cache/status")
    @Operation(summary = "Check if the singleton registry is initialized")
    public ResponseEntity<ApiResponse<Boolean>> cacheStatus() {
        return ResponseEntity.ok(ApiResponse.ok("Cache loaded: " + service.isCacheLoaded(), service.isCacheLoaded()));
    }
}
