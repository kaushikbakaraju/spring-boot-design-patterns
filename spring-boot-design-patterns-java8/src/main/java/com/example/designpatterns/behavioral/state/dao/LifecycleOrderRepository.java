package com.example.designpatterns.behavioral.state.dao;

import com.example.designpatterns.behavioral.state.model.LifecycleOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface LifecycleOrderRepository extends JpaRepository<LifecycleOrder, Long> {
    Optional<LifecycleOrder> findByOrderId(String orderId);
    List<LifecycleOrder> findByCurrentState(String state);
}
