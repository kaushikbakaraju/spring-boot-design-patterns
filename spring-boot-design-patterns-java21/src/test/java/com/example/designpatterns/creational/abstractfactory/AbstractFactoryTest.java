package com.example.designpatterns.creational.abstractfactory;

import com.example.designpatterns.creational.abstractfactory.implementation.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AbstractFactoryTest {

    @Test
    void usFactoryCreatesUsComponents() {
        RegionalNotificationFactory factory = RegionalNotificationFactory.forRegion("US");
        assertEquals("US", factory.getRegion());
        NotificationComponent email = factory.createEmailComponent();
        assertEquals("US", email.getRegion());
        assertEquals("EMAIL", email.getComponentType());
    }

    @Test
    void euFactoryCreatesEuComponents() {
        RegionalNotificationFactory factory = RegionalNotificationFactory.forRegion("EU");
        NotificationComponent sms = factory.createSmsComponent();
        assertEquals("EU", sms.getRegion());
        assertTrue(sms.render("Hello", "+49-123").contains("EU-SMS"));
    }

    @Test
    void usEmailRendersCorrectly() {
        RegionalNotificationFactory factory = RegionalNotificationFactory.forRegion("US");
        NotificationComponent email = factory.createEmailComponent();
        String output = email.render("Order shipped", "user@example.com");
        assertTrue(output.contains("US-EMAIL"));
        assertTrue(output.contains("user@example.com"));
    }

    @Test
    void unknownRegionThrows() {
        assertThrows(IllegalArgumentException.class, () -> RegionalNotificationFactory.forRegion("APAC"));
    }

    @Test
    void factoriesAreIndependent() {
        RegionalNotificationFactory us = RegionalNotificationFactory.forRegion("US");
        RegionalNotificationFactory eu = RegionalNotificationFactory.forRegion("EU");
        assertNotEquals(us.getClass(), eu.getClass());
    }
}
