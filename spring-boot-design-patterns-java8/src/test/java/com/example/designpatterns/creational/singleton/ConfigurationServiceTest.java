package com.example.designpatterns.creational.singleton;

import com.example.designpatterns.creational.singleton.dao.ConfigEntryRepository;
import com.example.designpatterns.creational.singleton.dto.ConfigRequest;
import com.example.designpatterns.creational.singleton.implementation.ApplicationConfigRegistry;
import com.example.designpatterns.creational.singleton.model.ConfigEntry;
import com.example.designpatterns.creational.singleton.service.ConfigurationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ConfigurationServiceTest {

    @Mock
    private ConfigEntryRepository repository;

    private ConfigurationService service;

    @BeforeEach
    void setUp() {
        service = new ConfigurationService(repository);
    }

    @Test
    void singletonReturnsTheSameInstance() {
        ApplicationConfigRegistry r1 = ApplicationConfigRegistry.getInstance();
        ApplicationConfigRegistry r2 = ApplicationConfigRegistry.getInstance();
        assertSame(r1, r2, "Singleton must return the same instance");
    }

    @Test
    void upsertCreatesNewEntry() {
        ConfigRequest req = new ConfigRequest("test.key", "test.value", "desc");
        when(repository.findByConfigKey("test.key")).thenReturn(Optional.empty());
        when(repository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        ConfigEntry result = service.upsert(req);
        assertEquals("test.key", result.getConfigKey());
        assertEquals("test.value", result.getConfigValue());
        verify(repository).save(any());
    }

    @Test
    void upsertUpdatesExistingEntry() {
        ConfigEntry existing = new ConfigEntry("app.name", "Old", "desc");
        ConfigRequest req = new ConfigRequest("app.name", "New", "desc");

        when(repository.findByConfigKey("app.name")).thenReturn(Optional.of(existing));
        when(repository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        ConfigEntry result = service.upsert(req);
        assertEquals("New", result.getConfigValue());
    }

    @Test
    void singletonCacheStoresValues() {
        ApplicationConfigRegistry registry = ApplicationConfigRegistry.getInstance();
        registry.put("unit.test.key", "unit.test.value");
        assertEquals("unit.test.value", registry.get("unit.test.key"));
    }
}
