package com.example.designpatterns.structural.flyweight.controller;

import com.example.designpatterns.common.response.ApiResponse;
import com.example.designpatterns.structural.flyweight.implementation.ProductCategoryFlyweight;
import com.example.designpatterns.structural.flyweight.model.Product;
import com.example.designpatterns.structural.flyweight.service.ProductCatalogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/flyweight/products")
@Tag(name = "Flyweight - Product Catalog", description = "Shared category metadata using Flyweight pattern")
public class ProductCatalogController {
    private final ProductCatalogService service;
    public ProductCatalogController(ProductCatalogService service) { this.service = service; }

    @GetMapping
    @Operation(summary = "List all products (categories loaded from flyweight pool)")
    public ResponseEntity<ApiResponse<List<Product>>> listAll() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAll()));
    }

    @GetMapping("/category/{code}")
    @Operation(summary = "Filter products by category code")
    public ResponseEntity<ApiResponse<List<Product>>> byCategory(@PathVariable String code) {
        return ResponseEntity.ok(ApiResponse.ok(service.findByCategory(code)));
    }

    @GetMapping("/categories")
    @Operation(summary = "Show the shared flyweight category pool")
    public ResponseEntity<ApiResponse<Map<String, ProductCategoryFlyweight>>> categories() {
        return ResponseEntity.ok(ApiResponse.ok("Flyweight pool (shared across all products)", service.getSharedCategories()));
    }

    @GetMapping("/pool-size")
    @Operation(summary = "Show how many flyweight objects are in the pool")
    public ResponseEntity<ApiResponse<Integer>> poolSize() {
        return ResponseEntity.ok(ApiResponse.ok("Flyweight objects in pool: " + service.getPoolSize(), service.getPoolSize()));
    }
}
