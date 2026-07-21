package com.example.designpatterns.structural.bridge;

import com.example.designpatterns.structural.bridge.implementation.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BridgeTest {

    @Test
    void alertViaEmail() {
        Notification n = new AlertNotification(new EmailSender());
        String result = n.send("user@example.com", "Server down");
        assertTrue(result.contains("EMAIL"));
        assertEquals("ALERT", n.getMessageType());
    }

    @Test
    void promoViaSms() {
        Notification n = new PromoNotification(new SmsSender());
        String result = n.send("+1-555-0100", "50% off sale");
        assertTrue(result.contains("SMS"));
        assertEquals("PROMO", n.getMessageType());
    }

    @Test
    void sameTypeCanUseDifferentChannels() {
        Notification emailAlert = new AlertNotification(new EmailSender());
        Notification smsAlert = new AlertNotification(new SmsSender());
        // Both are the same abstraction type but use different implementors (channels)
        assertEquals(emailAlert.getClass().getName(), smsAlert.getClass().getName());
        assertEquals("ALERT", emailAlert.getMessageType());
        assertEquals("ALERT", smsAlert.getMessageType());
        // The bridge separates abstraction from implementor — different channels, same type
        assertNotEquals(emailAlert.send("a@b.com", "test"), smsAlert.send("+1555", "test"));
    }

    @Test
    void bridgeSeparatesAbstractionFromImplementation() {
        MessageSender email = new EmailSender();
        MessageSender sms = new SmsSender();
        assertEquals("EMAIL", email.getChannelName());
        assertEquals("SMS", sms.getChannelName());
    }
}
