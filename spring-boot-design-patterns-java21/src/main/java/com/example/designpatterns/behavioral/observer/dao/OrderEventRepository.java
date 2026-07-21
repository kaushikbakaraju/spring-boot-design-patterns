package com.example.designpatterns.behavioral.observer.dao;

import com.example.designpatterns.behavioral.observer.model.OrderEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderEventRepository extends JpaRepository<OrderEvent, Long> {
    List<OrderEvent> findByOrderIdOrderByOccurredAtDesc(String orderId);
}
