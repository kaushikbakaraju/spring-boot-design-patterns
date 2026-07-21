package com.example.designpatterns.behavioral.visitor.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "cart_items")
public class CartItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long cartId;
    private String productName;
    private String category;
    private BigDecimal unitPrice;
    private int quantity;

    public CartItem() {}
    public CartItem(Long cartId, String productName, String category, BigDecimal unitPrice, int quantity) {
        this.cartId = cartId; this.productName = productName; this.category = category;
        this.unitPrice = unitPrice; this.quantity = quantity;
    }

    public Long getId() { return id; }
    public Long getCartId() { return cartId; }
    public String getProductName() { return productName; }
    public String getCategory() { return category; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }
    public BigDecimal getSubtotal() { return unitPrice.multiply(new BigDecimal(quantity)); }
}
