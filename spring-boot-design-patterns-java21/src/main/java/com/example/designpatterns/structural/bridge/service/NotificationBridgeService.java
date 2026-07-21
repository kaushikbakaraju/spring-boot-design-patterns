package com.example.designpatterns.structural.bridge.service;

import com.example.designpatterns.structural.bridge.dao.BridgeNotificationRepository;
import com.example.designpatterns.structural.bridge.dto.BridgeNotificationRequest;
import com.example.designpatterns.structural.bridge.implementation.*;
import com.example.designpatterns.structural.bridge.model.NotificationLog;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import java.util.List;

@Service
public class NotificationBridgeService {

    private final BridgeNotificationRepository repository;

    public NotificationBridgeService(BridgeNotificationRepository repository) {
        this.repository = repository;
    }

    @PostConstruct
    public void seed() {
        if (repository.count() == 0) {
            sendNotification(build("ALERT", "EMAIL", "ops@example.com", "Server CPU at 95%"));
            sendNotification(build("PROMO", "SMS", "+1-555-0100", "Flash sale: 50% off all items today!"));
        }
    }

    private BridgeNotificationRequest build(String type, String channel, String rec, String payload) {
        BridgeNotificationRequest r = new BridgeNotificationRequest();
        r.setMessageType(type); r.setChannel(channel); r.setRecipient(rec); r.setPayload(payload);
        return r;
    }

    @Transactional
    public NotificationLog sendNotification(BridgeNotificationRequest request) {
        MessageSender sender = createSender(request.getChannel());
        Notification notification = createNotification(request.getMessageType(), sender);
        String result = notification.send(request.getRecipient(), request.getPayload());
        return repository.save(new NotificationLog(request.getMessageType(), request.getChannel(), request.getRecipient(), request.getPayload(), result));
    }

    private MessageSender createSender(String channel) {
        switch (channel.toUpperCase()) {
            case "EMAIL": return new EmailSender();
            case "SMS":   return new SmsSender();
            default: throw new IllegalArgumentException("Unknown channel: " + channel);
        }
    }

    private Notification createNotification(String type, MessageSender sender) {
        switch (type.toUpperCase()) {
            case "ALERT": return new AlertNotification(sender);
            case "PROMO": return new PromoNotification(sender);
            default: throw new IllegalArgumentException("Unknown message type: " + type);
        }
    }

    public List<NotificationLog> findAll() { return repository.findAll(); }
    public List<NotificationLog> findByChannel(String channel) { return repository.findByChannel(channel.toUpperCase()); }
    public List<NotificationLog> findByType(String type) { return repository.findByMessageType(type.toUpperCase()); }
}
