package com.example.designpatterns.structural.flyweight.implementation;

import java.util.HashMap;
import java.util.Map;

/**
 * Flyweight Factory — shares intrinsic category metadata across thousands of products.
 * Category data is immutable and expensive to duplicate.
 */
public class ProductCategoryFactory {
    private static final Map<String, ProductCategoryFlyweight> pool = new HashMap<>();

    static {
        pool.put("ELECTRONICS", new ProductCategoryFlyweight("ELECTRONICS", "Electronics", "/icons/electronics.svg", "8%", "Electronic devices and accessories"));
        pool.put("BOOKS", new ProductCategoryFlyweight("BOOKS", "Books & Media", "/icons/books.svg", "0%", "Books, audiobooks, and digital media"));
        pool.put("CLOTHING", new ProductCategoryFlyweight("CLOTHING", "Clothing & Apparel", "/icons/clothing.svg", "5%", "Fashion and apparel"));
        pool.put("FOOD", new ProductCategoryFlyweight("FOOD", "Food & Grocery", "/icons/food.svg", "0%", "Groceries and food items"));
        pool.put("SPORTS", new ProductCategoryFlyweight("SPORTS", "Sports & Outdoors", "/icons/sports.svg", "5%", "Sports equipment and outdoor gear"));
    }

    public static ProductCategoryFlyweight getCategory(String code) {
        if (!pool.containsKey(code.toUpperCase())) throw new IllegalArgumentException("Unknown category: " + code);
        return pool.get(code.toUpperCase());
    }

    public static Map<String, ProductCategoryFlyweight> getAllCategories() { return new HashMap<>(pool); }
    public static int getPoolSize() { return pool.size(); }
}
