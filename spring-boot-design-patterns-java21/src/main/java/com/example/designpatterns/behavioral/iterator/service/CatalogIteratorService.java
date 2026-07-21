package com.example.designpatterns.behavioral.iterator.service;

import com.example.designpatterns.behavioral.iterator.dao.CatalogProductRepository;
import com.example.designpatterns.behavioral.iterator.implementation.*;
import com.example.designpatterns.behavioral.iterator.model.CatalogProduct;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.*;

@Service
public class CatalogIteratorService {
    private final CatalogProductRepository repository;

    public CatalogIteratorService(CatalogProductRepository repository) { this.repository = repository; }

    @PostConstruct
    public void seed() {
        if (repository.count() == 0) {
            repository.saveAll(Arrays.asList(
                new CatalogProduct("MacBook Pro", "ELECTRONICS", new BigDecimal("2499.99"), 50, 4.8),
                new CatalogProduct("iPhone 15", "ELECTRONICS", new BigDecimal("999.99"), 200, 4.7),
                new CatalogProduct("Running Shoes", "SPORTS", new BigDecimal("129.99"), 100, 4.5),
                new CatalogProduct("Design Patterns Book", "BOOKS", new BigDecimal("49.99"), 500, 4.9),
                new CatalogProduct("Yoga Mat", "SPORTS", new BigDecimal("39.99"), 300, 4.3),
                new CatalogProduct("Java Programming", "BOOKS", new BigDecimal("44.99"), 250, 4.6),
                new CatalogProduct("T-Shirt", "CLOTHING", new BigDecimal("24.99"), 1000, 4.2),
                new CatalogProduct("AirPods", "ELECTRONICS", new BigDecimal("249.99"), 150, 4.6)
            ));
        }
    }

    public Map<String, Object> getPage(int page, int size, String sortBy) {
        Page<CatalogProduct> pageData = repository.findAll(PageRequest.of(page, size, Sort.by(sortBy)));
        CatalogIterator iterator = new PagedCatalogIterator(pageData.getContent(), page, pageData.getTotalPages(), pageData.getTotalElements());
        List<CatalogProduct> items = new ArrayList<>();
        while (iterator.hasNext()) items.add(iterator.next());

        Map<String, Object> result = new HashMap<>();
        result.put("items", items); result.put("currentPage", iterator.currentPage());
        result.put("totalPages", iterator.totalPages()); result.put("totalElements", iterator.totalElements());
        result.put("pageSize", size);
        return result;
    }

    public Map<String, Object> getByCategory(String category) {
        List<CatalogProduct> all = repository.findAll();
        CategoryFilterIterator iterator = new CategoryFilterIterator(all, category);
        List<CatalogProduct> items = new ArrayList<>();
        while (iterator.hasNext()) items.add(iterator.next());

        Map<String, Object> result = new HashMap<>();
        result.put("category", category); result.put("items", items); result.put("totalElements", iterator.totalElements());
        return result;
    }
}
