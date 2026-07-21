package com.example.designpatterns.behavioral.iterator.implementation;

import com.example.designpatterns.behavioral.iterator.model.CatalogProduct;
import java.util.Iterator;

public interface CatalogIterator extends Iterator<CatalogProduct> {
    boolean hasPrevious();
    CatalogProduct previous();
    int totalPages();
    int currentPage();
    long totalElements();
}
