package com.example.designpatterns.behavioral.iterator.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "catalog_products")
public class CatalogProduct {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String category;
    private BigDecimal price;
    private int stockQuantity;
    private double rating;

    public CatalogProduct() {}
    public CatalogProduct(String name, String category, BigDecimal price, int stock, double rating) {
        this.name = name; this.category = category; this.price = price;
        this.stockQuantity = stock; this.rating = rating;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public BigDecimal getPrice() { return price; }
    public int getStockQuantity() { return stockQuantity; }
    public double getRating() { return rating; }
}
