# Singleton Pattern

## Intent
Ensure a class has only one instance and provide a global point of access to it.

## Business Domain
**Application Configuration Registry** — a centralised key-value store that must be consistent across the entire application. Multiple instances would lead to diverging configuration state.

## Implementations

| Variant | Class | Notes |
|---------|-------|-------|
| Lazy double-checked locking | `ApplicationConfigRegistry` | Thread-safe, created on first use |
| Eager initialisation | `EagerConfigRegistry` | Instantiated at class-load time |
| Enum-based *(Java 21 only)* | `EnumConfigRegistry` | Serialisation-safe, most robust |

## REST Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/api/singleton/config` | List all configuration entries |
| `GET` | `/api/singleton/config/{key}` | Retrieve value for a key |
| `PUT` | `/api/singleton/config/{key}` | Create or update a key |
| `DELETE` | `/api/singleton/config/{key}` | Remove a key |
| `GET` | `/api/singleton/config/cache/snapshot` | Inspect in-memory cache |

## Persistence
`ConfigEntry` → H2 in-memory table. `@PostConstruct` seeds 5 default entries on startup.

## Key Points
- The singleton bridges a persistent H2 store with an in-memory `ConcurrentHashMap` cache.
- `getInstance()` uses double-checked locking for thread safety without per-call synchronisation cost.
- Spring-managed beans are singletons by default; this pattern shows the *manual* variant for comparison.

## Java 8 vs Java 21
- Java 21 adds `EnumConfigRegistry` (enum singleton) — the recommended approach when the singleton does not require lazy initialisation.
- Java 21 uses a record `ConfigSnapshot(Map<String,String> entries, int size)` as the cache-snapshot response DTO.

