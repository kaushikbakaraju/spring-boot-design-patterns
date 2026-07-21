package com.example.designpatterns.behavioral.state.service;

import com.example.designpatterns.behavioral.state.dao.LifecycleOrderRepository;
import com.example.designpatterns.behavioral.state.dao.OrderStateHistoryRepository;
import com.example.designpatterns.behavioral.state.implementation.*;
import com.example.designpatterns.behavioral.state.model.LifecycleOrder;
import com.example.designpatterns.behavioral.state.model.OrderStateHistory;
import com.example.designpatterns.common.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderLifecycleService {
    private final LifecycleOrderRepository orderRepo;
    private final OrderStateHistoryRepository historyRepo;

    public OrderLifecycleService(LifecycleOrderRepository orderRepo, OrderStateHistoryRepository historyRepo) {
        this.orderRepo = orderRepo; this.historyRepo = historyRepo;
    }

    @PostConstruct
    public void seed() {
        if (orderRepo.count() == 0) {
            LifecycleOrder o = orderRepo.save(new LifecycleOrder("Alice", "Laptop", new BigDecimal("999.99")));
            transition(o.getOrderId(), "confirm");
            transition(o.getOrderId(), "process");
        }
    }

    @Transactional
    public LifecycleOrder createOrder(String customerName, String productName, BigDecimal amount) {
        return orderRepo.save(new LifecycleOrder(customerName, productName, amount));
    }

    @Transactional
    public LifecycleOrder transition(String orderId, String action) {
        LifecycleOrder order = orderRepo.findByOrderId(orderId).orElseThrow(() -> new NotFoundException("Order not found: " + orderId));
        String from = order.getCurrentState();
        OrderState state = OrderStateFactory.forState(from);

        switch (action.toLowerCase()) {
            case "confirm": state.confirm(order); break;
            case "process": state.process(order); break;
            case "ship":    state.ship(order); break;
            case "deliver": state.deliver(order); break;
            case "cancel":  state.cancel(order); break;
            default: throw new IllegalArgumentException("Unknown action: " + action);
        }

        LifecycleOrder updated = orderRepo.save(order);
        historyRepo.save(new OrderStateHistory(orderId, from, order.getCurrentState(), action.toUpperCase()));
        return updated;
    }

    public List<LifecycleOrder> findAll() { return orderRepo.findAll(); }
    public LifecycleOrder findByOrderId(String orderId) {
        return orderRepo.findByOrderId(orderId).orElseThrow(() -> new NotFoundException("Order not found: " + orderId));
    }
    public List<OrderStateHistory> getHistory(String orderId) {
        return historyRepo.findByOrderIdOrderByTransitionedAtDesc(orderId);
    }
}
