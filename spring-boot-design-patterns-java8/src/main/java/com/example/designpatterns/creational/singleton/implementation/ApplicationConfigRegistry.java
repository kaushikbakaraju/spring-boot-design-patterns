package com.example.designpatterns.creational.singleton.implementation;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Variation A: Classic thread-safe Singleton using double-checked locking.
 * The registry holds a local in-memory cache on top of the database layer.
 */
public class ApplicationConfigRegistry {

    private static volatile ApplicationConfigRegistry instance;
    private final Map<String, String> cache;

    private ApplicationConfigRegistry() {
        this.cache = new ConcurrentHashMap<>();
    }

    public static ApplicationConfigRegistry getInstance() {
        if (instance == null) {
            synchronized (ApplicationConfigRegistry.class) {
                if (instance == null) {
                    instance = new ApplicationConfigRegistry();
                }
            }
        }
        return instance;
    }

    public void put(String key, String value) {
        cache.put(key, value);
    }

    public String get(String key) {
        return cache.get(key);
    }

    public boolean contains(String key) {
        return cache.containsKey(key);
    }

    public void remove(String key) {
        cache.remove(key);
    }

    public Map<String, String> snapshot() {
        return new HashMap<>(cache);
    }

    public int size() {
        return cache.size();
    }
}
