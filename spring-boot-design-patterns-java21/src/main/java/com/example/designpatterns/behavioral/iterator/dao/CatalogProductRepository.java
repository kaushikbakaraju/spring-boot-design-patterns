package com.example.designpatterns.behavioral.iterator.dao;

import com.example.designpatterns.behavioral.iterator.model.CatalogProduct;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CatalogProductRepository extends JpaRepository<CatalogProduct, Long> {
    List<CatalogProduct> findByCategory(String category);
    Page<CatalogProduct> findAll(Pageable pageable);
    Page<CatalogProduct> findByCategory(String category, Pageable pageable);
}
