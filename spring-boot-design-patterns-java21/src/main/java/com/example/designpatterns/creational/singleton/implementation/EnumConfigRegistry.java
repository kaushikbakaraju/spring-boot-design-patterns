package com.example.designpatterns.creational.singleton.implementation;

import java.util.HashMap;
import java.util.Map;

/**
 * Java 21: Variation B — Enum-based Singleton.
 * The most concise and robust thread-safe singleton in Java.
 * Guaranteed singleton even against serialization and reflection attacks.
 * This is idiomatic Java — prefer this over double-checked locking.
 */
public enum EnumConfigRegistry {
    INSTANCE;

    private final Map<String, String> cache = new HashMap<>();

    public void put(String key, String value) { cache.put(key, value); }
    public String get(String key) { return cache.get(key); }
    public Map<String, String> snapshot() { return new HashMap<>(cache); }
    public int size() { return cache.size(); }
}
