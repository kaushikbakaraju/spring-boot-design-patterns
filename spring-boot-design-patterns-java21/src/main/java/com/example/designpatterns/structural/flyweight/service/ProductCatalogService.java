package com.example.designpatterns.structural.flyweight.service;

import com.example.designpatterns.structural.flyweight.dao.ProductFlyweightRepository;
import com.example.designpatterns.structural.flyweight.implementation.ProductCategoryFactory;
import com.example.designpatterns.structural.flyweight.implementation.ProductCategoryFlyweight;
import com.example.designpatterns.structural.flyweight.model.Product;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ProductCatalogService {
    private final ProductFlyweightRepository repository;

    public ProductCatalogService(ProductFlyweightRepository repository) { this.repository = repository; }

    @PostConstruct
    public void seed() {
        if (repository.count() == 0) {
            repository.save(new Product("MacBook Pro", "MB-001", new BigDecimal("2499.99"), "ELECTRONICS"));
            repository.save(new Product("iPhone 15", "IP-001", new BigDecimal("999.99"), "ELECTRONICS"));
            repository.save(new Product("Design Patterns Book", "BK-001", new BigDecimal("49.99"), "BOOKS"));
            repository.save(new Product("Running Shoes", "SH-001", new BigDecimal("129.99"), "SPORTS"));
            repository.save(new Product("T-Shirt", "TS-001", new BigDecimal("29.99"), "CLOTHING"));
        }
    }

    public List<Product> findAll() {
        return repository.findAll().stream().map(this::enrichWithFlyweight).collect(Collectors.toList());
    }

    public List<Product> findByCategory(String code) {
        return repository.findByCategoryCode(code.toUpperCase()).stream().map(this::enrichWithFlyweight).collect(Collectors.toList());
    }

    private Product enrichWithFlyweight(Product p) {
        try {
            ProductCategoryFlyweight fw = ProductCategoryFactory.getCategory(p.getCategoryCode());
            p.setCategoryDisplayName(fw.getDisplayName());
            p.setCategoryTaxRate(fw.getTaxRate());
        } catch (IllegalArgumentException ignored) {}
        return p;
    }

    public Map<String, ProductCategoryFlyweight> getSharedCategories() {
        return ProductCategoryFactory.getAllCategories();
    }

    public int getPoolSize() { return ProductCategoryFactory.getPoolSize(); }
}
