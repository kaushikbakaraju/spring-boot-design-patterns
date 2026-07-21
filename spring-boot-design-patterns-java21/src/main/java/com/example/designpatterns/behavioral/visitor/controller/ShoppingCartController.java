package com.example.designpatterns.behavioral.visitor.controller;

import com.example.designpatterns.behavioral.visitor.model.CartItem;
import com.example.designpatterns.behavioral.visitor.model.ShoppingCart;
import com.example.designpatterns.behavioral.visitor.service.ShoppingCartService;
import com.example.designpatterns.common.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/visitor/carts")
@Tag(name = "Visitor - Shopping Cart", description = "Tax, discount, and shipping calculation using Visitor pattern")
public class ShoppingCartController {
    private final ShoppingCartService service;
    public ShoppingCartController(ShoppingCartService service) { this.service = service; }

    @PostMapping
    @Operation(summary = "Create a new shopping cart")
    public ResponseEntity<ApiResponse<ShoppingCart>> create(@RequestBody Map<String, String> body) {
        return ResponseEntity.ok(ApiResponse.ok("Cart created", service.createCart(body.get("customerId"))));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get cart with visitor-calculated tax, discount, and shipping")
    public ResponseEntity<ApiResponse<ShoppingCart>> getCart(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(service.getCart(id)));
    }

    @PostMapping("/{id}/items")
    @Operation(summary = "Add item to cart")
    public ResponseEntity<ApiResponse<CartItem>> addItem(@PathVariable Long id, @RequestBody CartItem item) {
        return ResponseEntity.ok(ApiResponse.ok("Item added", service.addItem(id, item)));
    }

    @GetMapping
    @Operation(summary = "List all carts")
    public ResponseEntity<ApiResponse<List<ShoppingCart>>> listAll() {
        return ResponseEntity.ok(ApiResponse.ok(service.findAllCarts()));
    }
}
