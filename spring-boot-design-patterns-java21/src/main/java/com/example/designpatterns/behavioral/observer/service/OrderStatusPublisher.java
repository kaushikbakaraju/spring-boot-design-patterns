package com.example.designpatterns.behavioral.observer.service;

import com.example.designpatterns.behavioral.observer.dao.ObserverOrderRepository;
import com.example.designpatterns.behavioral.observer.dao.OrderEventRepository;
import com.example.designpatterns.behavioral.observer.implementation.*;
import com.example.designpatterns.behavioral.observer.model.ObserverOrder;
import com.example.designpatterns.behavioral.observer.model.OrderEvent;
import com.example.designpatterns.common.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class OrderStatusPublisher {
    private final ObserverOrderRepository orderRepo;
    private final OrderEventRepository eventRepo;
    private final List<OrderObserver> observers = new ArrayList<>(Arrays.asList(
            new EmailOrderObserver(), new SmsOrderObserver(), new WarehouseOrderObserver()
    ));

    public OrderStatusPublisher(ObserverOrderRepository orderRepo, OrderEventRepository eventRepo) {
        this.orderRepo = orderRepo; this.eventRepo = eventRepo;
    }

    @PostConstruct
    public void seed() {
        if (orderRepo.count() == 0) {
            ObserverOrder o = orderRepo.save(new ObserverOrder("alice@example.com", "+1-555-0100", "Laptop", new BigDecimal("999.99")));
            updateStatus(o.getOrderId(), "CONFIRMED");
        }
    }

    @Transactional
    public ObserverOrder createOrder(ObserverOrder order) {
        ObserverOrder saved = orderRepo.save(order);
        notifyObservers(saved, "NEW", "PENDING");
        return saved;
    }

    @Transactional
    public ObserverOrder updateStatus(String orderId, String newStatus) {
        ObserverOrder order = orderRepo.findByOrderId(orderId).orElseThrow(() -> new NotFoundException("Order not found: " + orderId));
        String oldStatus = order.getStatus();
        order.setStatus(newStatus);
        orderRepo.save(order);
        eventRepo.save(new OrderEvent(orderId, oldStatus, newStatus));
        notifyObservers(order, oldStatus, newStatus);
        return order;
    }

    private void notifyObservers(ObserverOrder order, String oldStatus, String newStatus) {
        for (OrderObserver observer : observers) observer.onStatusChange(order, oldStatus, newStatus);
    }

    public List<ObserverOrder> findAll() { return orderRepo.findAll(); }
    public List<OrderEvent> getEvents(String orderId) { return eventRepo.findByOrderIdOrderByOccurredAtDesc(orderId); }
    public List<String> getObserverNames() { return observers.stream().map(OrderObserver::getObserverName).collect(java.util.stream.Collectors.toList()); }
}
