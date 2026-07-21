package com.example.designpatterns.behavioral.strategy.dao;

import com.example.designpatterns.behavioral.strategy.model.PurchaseOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {}
