package com.example.designpatterns.creational.factorymethod.dao;

import com.example.designpatterns.creational.factorymethod.model.ShipmentOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ShipmentOrderRepository extends JpaRepository<ShipmentOrder, Long> {
    List<ShipmentOrder> findByProviderType(String providerType);
    Optional<ShipmentOrder> findByTrackingNumber(String trackingNumber);
}
