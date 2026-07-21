package com.example.designpatterns.structural.flyweight.dao;

import com.example.designpatterns.structural.flyweight.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductFlyweightRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategoryCode(String categoryCode);
}
