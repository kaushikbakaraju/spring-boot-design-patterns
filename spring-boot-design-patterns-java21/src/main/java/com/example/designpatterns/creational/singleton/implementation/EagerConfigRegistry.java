package com.example.designpatterns.creational.singleton.implementation;

import java.util.HashMap;
import java.util.Map;

/**
 * Variation B: Eager initialization Singleton.
 * Instance is created at class load time — simpler but wastes resources if never used.
 * Safe for multi-threaded environments without synchronization.
 */
public class EagerConfigRegistry {

    private static final EagerConfigRegistry INSTANCE = new EagerConfigRegistry();
    private final Map<String, String> cache = new HashMap<>();

    private EagerConfigRegistry() {}

    public static EagerConfigRegistry getInstance() {
        return INSTANCE;
    }

    public void put(String key, String value) { cache.put(key, value); }
    public String get(String key) { return cache.get(key); }
    public Map<String, String> snapshot() { return new HashMap<>(cache); }
}
