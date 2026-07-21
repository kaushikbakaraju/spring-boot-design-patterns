package com.example.designpatterns.structural.composite.controller;

import com.example.designpatterns.common.response.ApiResponse;
import com.example.designpatterns.structural.composite.model.OrgUnit;
import com.example.designpatterns.structural.composite.service.OrganizationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/composite/org")
@Tag(name = "Composite - Organization", description = "Organization hierarchy using Composite pattern")
public class OrganizationController {
    private final OrganizationService service;
    public OrganizationController(OrganizationService service) { this.service = service; }

    @GetMapping("/hierarchy")
    @Operation(summary = "Get full organization tree (composite)")
    public ResponseEntity<ApiResponse<OrgUnit>> hierarchy() {
        return ResponseEntity.ok(ApiResponse.ok(service.getFullHierarchy()));
    }

    @GetMapping
    @Operation(summary = "List all org units flat")
    public ResponseEntity<ApiResponse<List<OrgUnit>>> listAll() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll()));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get org unit by ID")
    public ResponseEntity<ApiResponse<OrgUnit>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(service.findById(id)));
    }

    @GetMapping("/headcount")
    @Operation(summary = "Get total headcount (recursive leaf + composite sum)")
    public ResponseEntity<ApiResponse<Integer>> totalHeadcount() {
        return ResponseEntity.ok(ApiResponse.ok(service.getTotalHeadcount()));
    }

    @PostMapping
    @Operation(summary = "Add a new org unit")
    public ResponseEntity<ApiResponse<OrgUnit>> add(@RequestBody OrgUnit unit) {
        return ResponseEntity.ok(ApiResponse.ok("Org unit added", service.add(unit)));
    }
}
