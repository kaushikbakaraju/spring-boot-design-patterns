package com.example.designpatterns.behavioral.interpreter.controller;

import com.example.designpatterns.behavioral.interpreter.dto.InterpreterRequest;
import com.example.designpatterns.behavioral.interpreter.model.DiscountRule;
import com.example.designpatterns.behavioral.interpreter.service.DiscountInterpreterService;
import com.example.designpatterns.common.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/interpreter/discounts")
@Tag(name = "Interpreter - Discount Rules", description = "DSL discount expression interpreter using Interpreter pattern")
public class DiscountRuleController {
    private final DiscountInterpreterService service;
    public DiscountRuleController(DiscountInterpreterService service) { this.service = service; }

    @PostMapping("/evaluate")
    @Operation(summary = "Evaluate a discount expression (e.g. 'FIXED:25', 'PERCENT:15', 'SEASONAL:SUMMER')")
    public ResponseEntity<ApiResponse<Map<String, Object>>> evaluate(@Valid @RequestBody InterpreterRequest request) {
        return ResponseEntity.ok(ApiResponse.ok(service.evaluate(request.getExpression(), request.getUnitPrice(), request.getQuantity())));
    }

    @GetMapping
    @Operation(summary = "List all saved discount rules")
    public ResponseEntity<ApiResponse<List<DiscountRule>>> listAll() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll()));
    }

    @GetMapping("/active")
    @Operation(summary = "List active discount rules")
    public ResponseEntity<ApiResponse<List<DiscountRule>>> listActive() {
        return ResponseEntity.ok(ApiResponse.ok(service.findActive()));
    }

    @PostMapping("/rules")
    @Operation(summary = "Save a new discount rule")
    public ResponseEntity<ApiResponse<DiscountRule>> saveRule(@RequestBody DiscountRule rule) {
        return ResponseEntity.ok(ApiResponse.ok("Rule saved", service.saveRule(rule)));
    }
}
