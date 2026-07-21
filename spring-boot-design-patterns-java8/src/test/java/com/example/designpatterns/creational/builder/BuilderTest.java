package com.example.designpatterns.creational.builder;

import com.example.designpatterns.creational.builder.implementation.CustomerOrderBuilder;
import com.example.designpatterns.creational.builder.model.CustomerOrder;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class BuilderTest {

    @Test
    void buildsOrderWithMandatoryFields() {
        CustomerOrder order = new CustomerOrderBuilder("Alice", "alice@example.com")
                .shippingAddress("123 Main St")
                .addItem("Laptop", new BigDecimal("999.99"))
                .build();

        assertEquals("Alice", order.getCustomerName());
        assertEquals("123 Main St", order.getShippingAddress());
        assertEquals(1, order.getItems().size());
        assertEquals(new BigDecimal("999.99"), order.getTotalAmount());
    }

    @Test
    void buildsGiftOrder() {
        CustomerOrder order = new CustomerOrderBuilder("Bob", "bob@example.com")
                .shippingAddress("456 Oak Ave")
                .addItem("Headphones", new BigDecimal("149.99"))
                .withGiftWrapping("Happy Birthday!")
                .build();

        assertTrue(order.isGiftWrapping());
        assertEquals("Happy Birthday!", order.getGiftMessage());
        assertEquals(new BigDecimal("154.98"), order.getTotalAmount());
    }

    @Test
    void billingDefaultsToShipping() {
        CustomerOrder order = new CustomerOrderBuilder("Carol", "carol@example.com")
                .shippingAddress("789 Pine Rd")
                .addItem("Book", new BigDecimal("19.99"))
                .build();

        assertEquals(order.getShippingAddress(), order.getBillingAddress());
    }

    @Test
    void requiresShippingAddress() {
        assertThrows(IllegalStateException.class, () ->
                new CustomerOrderBuilder("Dave", "dave@example.com")
                        .addItem("Item", new BigDecimal("10.00"))
                        .build()
        );
    }

    @Test
    void requiresAtLeastOneItem() {
        assertThrows(IllegalStateException.class, () ->
                new CustomerOrderBuilder("Eve", "eve@example.com")
                        .shippingAddress("123 St")
                        .build()
        );
    }

    @Test
    void accumulatesTotalFromMultipleItems() {
        CustomerOrder order = new CustomerOrderBuilder("Frank", "frank@example.com")
                .shippingAddress("100 Ave")
                .addItem("A", new BigDecimal("10.00"))
                .addItem("B", new BigDecimal("20.00"))
                .addItem("C", new BigDecimal("30.00"))
                .build();

        assertEquals(new BigDecimal("60.00"), order.getTotalAmount());
    }
}
