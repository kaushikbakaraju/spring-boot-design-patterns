package com.example.designpatterns.behavioral.state.dao;

import com.example.designpatterns.behavioral.state.model.OrderStateHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderStateHistoryRepository extends JpaRepository<OrderStateHistory, Long> {
    List<OrderStateHistory> findByOrderIdOrderByTransitionedAtDesc(String orderId);
}
