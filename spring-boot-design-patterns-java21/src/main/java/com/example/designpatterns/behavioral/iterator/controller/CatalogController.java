package com.example.designpatterns.behavioral.iterator.controller;

import com.example.designpatterns.behavioral.iterator.service.CatalogIteratorService;
import com.example.designpatterns.common.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/iterator/catalog")
@Tag(name = "Iterator - Product Catalog", description = "Custom catalog iteration (paged and filtered) using Iterator pattern")
public class CatalogController {
    private final CatalogIteratorService service;
    public CatalogController(CatalogIteratorService service) { this.service = service; }

    @GetMapping("/page")
    @Operation(summary = "Iterate catalog page by page (PagedCatalogIterator)")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "3") int size,
            @RequestParam(defaultValue = "name") String sortBy) {
        return ResponseEntity.ok(ApiResponse.ok(service.getPage(page, size, sortBy)));
    }

    @GetMapping("/category/{category}")
    @Operation(summary = "Iterate catalog filtered by category (CategoryFilterIterator)")
    public ResponseEntity<ApiResponse<Map<String, Object>>> byCategory(@PathVariable String category) {
        return ResponseEntity.ok(ApiResponse.ok(service.getByCategory(category)));
    }
}
