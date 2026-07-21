package com.example.designpatterns.structural.proxy.controller;

import com.example.designpatterns.common.response.ApiResponse;
import com.example.designpatterns.structural.proxy.model.Report;
import com.example.designpatterns.structural.proxy.service.ProxyReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proxy/reports")
@Tag(name = "Proxy - Report Access", description = "Role-based report access using Proxy pattern")
public class ReportController {
    private final ProxyReportService service;
    public ReportController(ProxyReportService service) { this.service = service; }

    @GetMapping
    @Operation(summary = "List reports visible to the requesting role")
    public ResponseEntity<ApiResponse<List<Report>>> listAll(@RequestParam(defaultValue = "VIEWER") String role) {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll(role)));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a specific report (proxy enforces role access)")
    public ResponseEntity<ApiResponse<Report>> getById(@PathVariable Long id, @RequestParam(defaultValue = "VIEWER") String role) {
        return ResponseEntity.ok(ApiResponse.ok(service.findById(id, role)));
    }

    @GetMapping("/admin/all")
    @Operation(summary = "Admin view: all reports without proxy filtering")
    public ResponseEntity<ApiResponse<List<Report>>> adminAll() {
        return ResponseEntity.ok(ApiResponse.ok(service.listAllAdmin()));
    }
}
