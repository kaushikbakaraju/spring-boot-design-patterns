package com.example.designpatterns.behavioral.iterator.implementation;

import com.example.designpatterns.behavioral.iterator.model.CatalogProduct;
import java.util.List;

/**
 * Variation A: Page-based catalog iterator. Iterates products page by page.
 */
public class PagedCatalogIterator implements CatalogIterator {
    private final List<CatalogProduct> currentPage;
    private final int pageNumber;
    private final int totalPages;
    private final long totalElements;
    private int index = 0;

    public PagedCatalogIterator(List<CatalogProduct> currentPage, int pageNumber, int totalPages, long totalElements) {
        this.currentPage = currentPage; this.pageNumber = pageNumber;
        this.totalPages = totalPages; this.totalElements = totalElements;
    }

    @Override public boolean hasNext() { return index < currentPage.size(); }
    @Override public CatalogProduct next() { return currentPage.get(index++); }
    @Override public boolean hasPrevious() { return index > 0; }
    @Override public CatalogProduct previous() { return currentPage.get(--index); }
    @Override public int totalPages() { return totalPages; }
    @Override public int currentPage() { return pageNumber; }
    @Override public long totalElements() { return totalElements; }
}
