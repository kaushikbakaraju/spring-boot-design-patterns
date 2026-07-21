package com.example.designpatterns.structural.decorator.dao;

import com.example.designpatterns.structural.decorator.model.PricedOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PricedOrderRepository extends JpaRepository<PricedOrder, Long> {}
