package com.example.designpatterns.creational.factorymethod.service;

import com.example.designpatterns.common.exception.NotFoundException;
import com.example.designpatterns.creational.factorymethod.dao.ShipmentOrderRepository;
import com.example.designpatterns.creational.factorymethod.dto.ShipmentRequest;
import com.example.designpatterns.creational.factorymethod.implementation.ShippingProvider;
import com.example.designpatterns.creational.factorymethod.implementation.ShippingProviderFactory;
import com.example.designpatterns.creational.factorymethod.model.ShipmentOrder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Service
public class ShippingService {

    private final ShipmentOrderRepository repository;

    public ShippingService(ShipmentOrderRepository repository) {
        this.repository = repository;
    }

    @PostConstruct
    public void seed() {
        if (repository.count() == 0) {
            ship(new ShipmentRequest() {{
                setProviderType("FEDEX"); setSenderAddress("123 Main St, NY"); setRecipientAddress("456 Elm St, LA"); setWeightKg(new BigDecimal("2.5"));
            }});
            ship(new ShipmentRequest() {{
                setProviderType("UPS"); setSenderAddress("789 Oak Ave, Chicago"); setRecipientAddress("321 Pine Rd, Houston"); setWeightKg(new BigDecimal("1.2"));
            }});
            ship(new ShipmentRequest() {{
                setProviderType("DHL"); setSenderAddress("100 Market St, SF"); setRecipientAddress("200 Broadway, NY"); setWeightKg(new BigDecimal("5.0"));
            }});
        }
    }

    @Transactional
    public ShipmentOrder ship(ShipmentRequest request) {
        ShippingProvider provider = ShippingProviderFactory.create(request.getProviderType());
        ShipmentOrder order = new ShipmentOrder(
                request.getProviderType(),
                request.getSenderAddress(),
                request.getRecipientAddress(),
                request.getWeightKg()
        );
        order.setTrackingNumber(provider.generateTrackingNumber());
        order.setShippingCost(provider.calculateCost(request.getWeightKg()));
        order.setStatus("SHIPPED");
        return repository.save(order);
    }

    public List<ShipmentOrder> findAll() {
        return repository.findAll();
    }

    public List<ShipmentOrder> findByProvider(String providerType) {
        return repository.findByProviderType(providerType.toUpperCase());
    }

    public ShipmentOrder findByTracking(String trackingNumber) {
        return repository.findByTrackingNumber(trackingNumber)
                .orElseThrow(() -> new NotFoundException("Shipment not found: " + trackingNumber));
    }

    public List<String> availableProviders() {
        return Arrays.asList("FEDEX", "UPS", "DHL");
    }
}
