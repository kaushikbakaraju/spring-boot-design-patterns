package com.example.designpatterns.behavioral.templatemethod.controller;

import com.example.designpatterns.behavioral.templatemethod.dto.ReportRequest;
import com.example.designpatterns.behavioral.templatemethod.model.GeneratedReport;
import com.example.designpatterns.behavioral.templatemethod.service.ReportGeneratorService;
import com.example.designpatterns.common.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/template-method/reports")
@Tag(name = "Template Method - Report Generator", description = "Report generation with common skeleton using Template Method pattern")
public class ReportGeneratorController {
    private final ReportGeneratorService service;
    public ReportGeneratorController(ReportGeneratorService service) { this.service = service; }

    @PostMapping
    @Operation(summary = "Generate a report in PDF, CSV, or HTML format using same template skeleton")
    public ResponseEntity<ApiResponse<GeneratedReport>> generate(@Valid @RequestBody ReportRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Report generated", service.generate(request)));
    }

    @GetMapping
    @Operation(summary = "List all generated reports")
    public ResponseEntity<ApiResponse<List<GeneratedReport>>> listAll() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll()));
    }

    @GetMapping("/format/{format}")
    @Operation(summary = "Filter reports by format (PDF, CSV, HTML)")
    public ResponseEntity<ApiResponse<List<GeneratedReport>>> byFormat(@PathVariable String format) {
        return ResponseEntity.ok(ApiResponse.ok(service.findByFormat(format)));
    }

    @GetMapping("/formats")
    @Operation(summary = "List available report formats")
    public ResponseEntity<ApiResponse<List<String>>> formats() {
        return ResponseEntity.ok(ApiResponse.ok(service.availableFormats()));
    }
}
