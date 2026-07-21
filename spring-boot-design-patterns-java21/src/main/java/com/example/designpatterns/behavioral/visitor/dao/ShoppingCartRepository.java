package com.example.designpatterns.behavioral.visitor.dao;

import com.example.designpatterns.behavioral.visitor.model.ShoppingCart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ShoppingCartRepository extends JpaRepository<ShoppingCart, Long> {
    List<ShoppingCart> findByCustomerId(String customerId);
}
