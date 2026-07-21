package com.example.designpatterns.creational.singleton.service;

import com.example.designpatterns.common.exception.NotFoundException;
import com.example.designpatterns.creational.singleton.dao.ConfigEntryRepository;
import com.example.designpatterns.creational.singleton.dto.ConfigRequest;
import com.example.designpatterns.creational.singleton.implementation.ApplicationConfigRegistry;
import com.example.designpatterns.creational.singleton.model.ConfigEntry;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import java.util.List;
import java.util.Map;

@Service
public class ConfigurationService {

    private final ConfigEntryRepository repository;
    private final ApplicationConfigRegistry registry = ApplicationConfigRegistry.getInstance();

    public ConfigurationService(ConfigEntryRepository repository) {
        this.repository = repository;
    }

    @PostConstruct
    public void seedDefaults() {
        if (repository.count() == 0) {
            repository.save(new ConfigEntry("app.name", "Design Patterns Demo", "Application display name"));
            repository.save(new ConfigEntry("app.version", "1.0.0", "Current version"));
            repository.save(new ConfigEntry("feature.dark-mode", "true", "Enable dark mode UI"));
            repository.save(new ConfigEntry("max.retry.count", "3", "Max API retry attempts"));
            repository.save(new ConfigEntry("cache.ttl.seconds", "300", "Cache time-to-live"));
        }
        repository.findAll().forEach(e -> registry.put(e.getConfigKey(), e.getConfigValue()));
    }

    public List<ConfigEntry> findAll() {
        return repository.findAll();
    }

    public ConfigEntry findByKey(String key) {
        return repository.findByConfigKey(key)
                .orElseThrow(() -> new NotFoundException("Config key not found: " + key));
    }

    @Transactional
    public ConfigEntry upsert(ConfigRequest request) {
        ConfigEntry entry = repository.findByConfigKey(request.getKey())
                .orElse(new ConfigEntry(request.getKey(), request.getValue(), request.getDescription()));
        entry.setConfigValue(request.getValue());
        if (request.getDescription() != null) {
            entry.setDescription(request.getDescription());
        }
        ConfigEntry saved = repository.save(entry);
        registry.put(saved.getConfigKey(), saved.getConfigValue());
        return saved;
    }

    @Transactional
    public void delete(String key) {
        ConfigEntry entry = findByKey(key);
        repository.delete(entry);
        registry.remove(key);
    }

    public Map<String, String> getCacheSnapshot() {
        return registry.snapshot();
    }

    public String getCacheValue(String key) {
        return registry.get(key);
    }

    public boolean isCacheLoaded() {
        return registry.size() > 0;
    }
}
