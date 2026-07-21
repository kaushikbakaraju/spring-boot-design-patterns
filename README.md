# Spring Boot Design Patterns

A production-quality educational repository demonstrating all **23 Gang-of-Four design patterns** across two independently buildable Spring Boot modules.

## Module Structure

| Module | Java | Spring Boot | Port | Swagger UI |
|--------|------|-------------|------|------------|
| `spring-boot-design-patterns-java8` | Java 8 | 2.7.18 | 8080 | http://localhost:8080/swagger-ui/index.html |
| `spring-boot-design-patterns-java21` | Java 21 | 3.2.5 | 8081 | http://localhost:8081/swagger-ui/index.html |

Both modules implement the same 23 patterns with the same business domains and REST endpoints. The Java 21 module adds language-feature enhancements where they improve clarity (records, sealed interfaces, text blocks, pattern matching).

---

## Prerequisites

| Tool | Version |
|------|---------|
| Java | 8+ for java8 module; 21+ for java21 module |
| Maven | 3.6+ (or use the Maven wrapper) |

---

## Building & Running

### Build both modules (from repo root)
```bash
mvn clean package -pl spring-boot-design-patterns-java8
mvn clean package -pl spring-boot-design-patterns-java21
```

### Run Java 8 module (port 8080)
```bash
cd spring-boot-design-patterns-java8
mvn spring-boot:run
```

### Run Java 21 module (port 8081)
```bash
cd spring-boot-design-patterns-java21
mvn spring-boot:run
```

### Run tests
```bash
# Java 8 module (75 tests)
cd spring-boot-design-patterns-java8 && mvn test

# Java 21 module (87 tests)
cd spring-boot-design-patterns-java21 && mvn test
```

---

## All 23 Patterns

### Creational Patterns (5)

| # | Pattern | Business Domain | Base Path | README |
|---|---------|----------------|-----------|--------|
| 1 | **Singleton** | Application config registry | `/api/singleton/config` | [README](spring-boot-design-patterns-java8/src/main/java/com/example/designpatterns/creational/singleton/README.md) |
| 2 | **Factory Method** | Shipping providers (FedEx/UPS/DHL) | `/api/factory-method/shipping` | [README](spring-boot-design-patterns-java8/src/main/java/com/example/designpatterns/creational/factorymethod/README.md) |
| 3 | **Abstract Factory** | Regional notification components (US/EU) | `/api/abstract-factory/notifications` | [README](spring-boot-design-patterns-java8/src/main/java/com/example/designpatterns/creational/abstractfactory/README.md) |
| 4 | **Builder** | Customer orders with validation | `/api/builder/orders` | [README](spring-boot-design-patterns-java8/src/main/java/com/example/designpatterns/creational/builder/README.md) |
| 5 | **Prototype** | Document template cloning | `/api/prototype/templates` | [README](spring-boot-design-patterns-java8/src/main/java/com/example/designpatterns/creational/prototype/README.md) |

### Structural Patterns (7)

| # | Pattern | Business Domain | Base Path | README |
|---|---------|----------------|-----------|--------|
| 6 | **Adapter** | Legacy payment gateway normalisation | `/api/adapter/payments` | [README](spring-boot-design-patterns-java8/src/main/java/com/example/designpatterns/structural/adapter/README.md) |
| 7 | **Bridge** | Notification type × channel matrix | `/api/bridge/notifications` | [README](spring-boot-design-patterns-java8/src/main/java/com/example/designpatterns/structural/bridge/README.md) |
| 8 | **Composite** | Organisation hierarchy with headcount | `/api/composite/org` | [README](spring-boot-design-patterns-java8/src/main/java/com/example/designpatterns/structural/composite/README.md) |
| 9 | **Decorator** | Stackable price calculators | `/api/decorator/price` | [README](spring-boot-design-patterns-java8/src/main/java/com/example/designpatterns/structural/decorator/README.md) |
| 10 | **Facade** | E-commerce checkout subsystem | `/api/facade/checkout` | [README](spring-boot-design-patterns-java8/src/main/java/com/example/designpatterns/structural/facade/README.md) |
| 11 | **Flyweight** | Product category instance pool | `/api/flyweight/products` | [README](spring-boot-design-patterns-java8/src/main/java/com/example/designpatterns/structural/flyweight/README.md) |
| 12 | **Proxy** | Role-based report access control | `/api/proxy/reports` | [README](spring-boot-design-patterns-java8/src/main/java/com/example/designpatterns/structural/proxy/README.md) |

### Behavioral Patterns (11)

| # | Pattern | Business Domain | Base Path | README |
|---|---------|----------------|-----------|--------|
| 13 | **Chain of Responsibility** | Purchase approval workflow | `/api/chain/approvals` | [README](spring-boot-design-patterns-java8/src/main/java/com/example/designpatterns/behavioral/chainofresponsibility/README.md) |
| 14 | **Command** | Task management with undo | `/api/command/tasks` | [README](spring-boot-design-patterns-java8/src/main/java/com/example/designpatterns/behavioral/command/README.md) |
| 15 | **Interpreter** | Discount DSL for promotions | `/api/interpreter/promotions` | [README](spring-boot-design-patterns-java8/src/main/java/com/example/designpatterns/behavioral/interpreter/README.md) |
| 16 | **Iterator** | Paged + filtered product catalogue | `/api/iterator/products` | [README](spring-boot-design-patterns-java8/src/main/java/com/example/designpatterns/behavioral/iterator/README.md) |
| 17 | **Mediator** | Chat room message routing | `/api/mediator/rooms` | [README](spring-boot-design-patterns-java8/src/main/java/com/example/designpatterns/behavioral/mediator/README.md) |
| 18 | **Memento** | Document editor version history | `/api/memento/documents` | [README](spring-boot-design-patterns-java8/src/main/java/com/example/designpatterns/behavioral/memento/README.md) |
| 19 | **Observer** | Order status change notifications | `/api/observer/orders` | [README](spring-boot-design-patterns-java8/src/main/java/com/example/designpatterns/behavioral/observer/README.md) |
| 20 | **State** | Order lifecycle state machine | `/api/state/orders` | [README](spring-boot-design-patterns-java8/src/main/java/com/example/designpatterns/behavioral/state/README.md) |
| 21 | **Strategy** | Interchangeable discount algorithms | `/api/strategy/orders` | [README](spring-boot-design-patterns-java8/src/main/java/com/example/designpatterns/behavioral/strategy/README.md) |
| 22 | **Template Method** | Pluggable report format generation | `/api/template-method/reports` | [README](spring-boot-design-patterns-java8/src/main/java/com/example/designpatterns/behavioral/templatemethod/README.md) |
| 23 | **Visitor** | Shopping cart tax/discount/shipping | `/api/visitor/carts` | [README](spring-boot-design-patterns-java8/src/main/java/com/example/designpatterns/behavioral/visitor/README.md) |

---

## Java 8 vs Java 21 Differences

| Feature | Java 8 Module | Java 21 Module |
|---------|---------------|----------------|
| **Records** | Manual DTOs with getters | `record ShipmentResponse(...)` etc. |
| **Sealed interfaces** | N/A | `SealedOrderState` — compiler-enforced exhaustive switch |
| **Text blocks** | String concatenation | `JsonReportGenerator` uses `"""..."""` for JSON templates |
| **Pattern matching `instanceof`** | `if (x instanceof Foo) { Foo f = (Foo) x; }` | `if (x instanceof Foo f) { }` in `SmartDiscountStrategy` |
| **Enhanced switch** | `switch` statement | `switch` expression in `SealedOrderState.describeTransitions()` |
| **Enum singleton** | N/A | `EnumConfigRegistry` — serialisation-safe singleton |
| **Spring Boot** | 2.7.18 | 3.2.5 |
| **Namespace** | `javax.*` | `jakarta.*` |
| **OpenAPI library** | `springdoc-openapi-ui 1.7.0` | `springdoc-openapi-starter-webmvc-ui 2.5.0` |
| **Swagger path** | `/swagger-ui/index.html` | `/swagger-ui/index.html` |
| **Port** | 8080 | 8081 |

### Java 21-Only Files

| File | Pattern | Feature |
|------|---------|---------|
| `EnumConfigRegistry.java` | Singleton | Enum singleton variant |
| `SealedOrderState.java` | State | Sealed interface + record states |
| `JsonReportGenerator.java` | Template Method | Text blocks |
| `SmartDiscountStrategy.java` | Strategy | Pattern matching instanceof |
| `ShipmentResponse.java` | Factory Method | Record DTO |

---

## Architecture Decisions

- **H2 in-memory** — all patterns that need persistence use H2 so the repo is self-contained; no external database required.
- **`@PostConstruct` seeding** — each service seeds realistic data on startup so every endpoint works immediately after `mvn spring-boot:run`.
- **`ApiResponse<T>` wrapper** — all endpoints return `{ success, message, data, timestamp }` for consistent tooling.
- **Constructor injection** — no `@Autowired` field injection anywhere; dependencies are visible and testable.
- **Centralised error handling** — `GlobalExceptionHandler` maps `NotFoundException` → 404, `AccessDeniedException` → 403, `MethodArgumentNotValidException` → 400, `IllegalArgumentException` → 400.
- **Two implementation variants per pattern** — each pattern has at least two concrete variants to show the design space (e.g., lazy vs eager singleton, paged vs filtered iterator).
- **Facade uses in-memory inventory** — the facade pattern is about coordination, not persistence; in-memory state is the right trade-off there.

---

## H2 Console

Both modules expose the H2 web console:

| Module | URL |
|--------|-----|
| Java 8 | http://localhost:8080/h2-console (`jdbc:h2:mem:designpatternsdb`) |
| Java 21 | http://localhost:8081/h2-console (`jdbc:h2:mem:designpatternsdb`) |
