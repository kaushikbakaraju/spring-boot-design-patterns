package com.example.designpatterns.behavioral.observer.dao;

import com.example.designpatterns.behavioral.observer.model.ObserverOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ObserverOrderRepository extends JpaRepository<ObserverOrder, Long> {
    Optional<ObserverOrder> findByOrderId(String orderId);
}
