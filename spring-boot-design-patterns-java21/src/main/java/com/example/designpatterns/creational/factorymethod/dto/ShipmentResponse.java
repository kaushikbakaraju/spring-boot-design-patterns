package com.example.designpatterns.creational.factorymethod.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Java 21: Record — immutable DTO with auto-generated equals/hashCode/toString.
 * Replaces verbose POJO DTO with a single-line declaration.
 */
public record ShipmentResponse(
        Long id,
        String trackingNumber,
        String providerType,
        BigDecimal shippingCost,
        int estimatedDays,
        String status,
        LocalDateTime createdAt
) {}
