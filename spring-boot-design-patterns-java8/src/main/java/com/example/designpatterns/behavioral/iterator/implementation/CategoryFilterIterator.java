package com.example.designpatterns.behavioral.iterator.implementation;

import com.example.designpatterns.behavioral.iterator.model.CatalogProduct;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Variation B: Category-filtered catalog iterator. Filters on iteration.
 */
public class CategoryFilterIterator implements CatalogIterator {
    private final List<CatalogProduct> filtered;
    private int index = 0;
    private final int totalPages;
    private final long totalElements;

    public CategoryFilterIterator(List<CatalogProduct> all, String category) {
        this.filtered = all.stream().filter(p -> category.equalsIgnoreCase(p.getCategory())).collect(Collectors.toList());
        this.totalElements = filtered.size();
        this.totalPages = 1;
    }

    @Override public boolean hasNext() { return index < filtered.size(); }
    @Override public CatalogProduct next() { return filtered.get(index++); }
    @Override public boolean hasPrevious() { return index > 0; }
    @Override public CatalogProduct previous() { return filtered.get(--index); }
    @Override public int totalPages() { return totalPages; }
    @Override public int currentPage() { return 0; }
    @Override public long totalElements() { return totalElements; }
}
