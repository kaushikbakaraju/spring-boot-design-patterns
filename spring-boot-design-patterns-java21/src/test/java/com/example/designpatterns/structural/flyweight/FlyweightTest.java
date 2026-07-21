package com.example.designpatterns.structural.flyweight;

import com.example.designpatterns.structural.flyweight.implementation.ProductCategoryFactory;
import com.example.designpatterns.structural.flyweight.implementation.ProductCategoryFlyweight;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FlyweightTest {
    @Test
    void sameInstanceReturnedForSameCategory() {
        ProductCategoryFlyweight a = ProductCategoryFactory.getCategory("ELECTRONICS");
        ProductCategoryFlyweight b = ProductCategoryFactory.getCategory("ELECTRONICS");
        assertSame(a, b, "Flyweight pool must return same instance");
    }

    @Test
    void differentCategoriesAreDifferentInstances() {
        ProductCategoryFlyweight electronics = ProductCategoryFactory.getCategory("ELECTRONICS");
        ProductCategoryFlyweight books = ProductCategoryFactory.getCategory("BOOKS");
        assertNotSame(electronics, books);
    }

    @Test
    void poolSizeIsFixed() {
        assertEquals(5, ProductCategoryFactory.getPoolSize());
    }

    @Test
    void unknownCategoryThrows() {
        assertThrows(IllegalArgumentException.class, () -> ProductCategoryFactory.getCategory("WEAPONS"));
    }
}
