package com.example.designpatterns.creational.abstractfactory.service;

import com.example.designpatterns.creational.abstractfactory.dao.NotificationLogRepository;
import com.example.designpatterns.creational.abstractfactory.dto.NotificationRequest;
import com.example.designpatterns.creational.abstractfactory.implementation.NotificationComponent;
import com.example.designpatterns.creational.abstractfactory.implementation.RegionalNotificationFactory;
import com.example.designpatterns.creational.abstractfactory.model.NotificationLog;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import java.util.Arrays;
import java.util.List;

@Service
public class RegionalNotificationService {

    private final NotificationLogRepository repository;

    public RegionalNotificationService(NotificationLogRepository repository) {
        this.repository = repository;
    }

    @PostConstruct
    public void seed() {
        if (repository.count() == 0) {
            send(new NotificationRequest() {{ setRegion("US"); setComponentType("EMAIL"); setRecipient("alice@example.com"); setMessage("Your order has shipped!"); }});
            send(new NotificationRequest() {{ setRegion("EU"); setComponentType("SMS"); setRecipient("+49-123-456789"); setMessage("Ihre Bestellung wurde versendet!"); }});
        }
    }

    @Transactional
    public NotificationLog send(NotificationRequest request) {
        RegionalNotificationFactory factory = RegionalNotificationFactory.forRegion(request.getRegion());
        NotificationComponent component;
        switch (request.getComponentType().toUpperCase()) {
            case "EMAIL": component = factory.createEmailComponent(); break;
            case "SMS":   component = factory.createSmsComponent(); break;
            default: throw new IllegalArgumentException("Unknown component type: " + request.getComponentType());
        }
        String rendered = component.render(request.getMessage(), request.getRecipient());
        return repository.save(new NotificationLog(request.getRegion().toUpperCase(), request.getComponentType().toUpperCase(), request.getRecipient(), request.getMessage(), rendered));
    }

    public List<NotificationLog> findAll() {
        return repository.findAll();
    }

    public List<NotificationLog> findByRegion(String region) {
        return repository.findByRegion(region.toUpperCase());
    }

    public List<String> availableRegions() {
        return Arrays.asList("US", "EU");
    }
}
