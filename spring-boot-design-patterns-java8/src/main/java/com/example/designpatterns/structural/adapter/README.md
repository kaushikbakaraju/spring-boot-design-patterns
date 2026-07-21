# Adapter Pattern

## Intent
Convert the interface of a class into another interface clients expect. Lets classes work together that couldn't otherwise because of incompatible interfaces.

## Business Domain
**Payment Gateway Migration** — a legacy payment gateway returns raw `Map<String, Object>` responses with vendor-specific keys. The adapter wraps it, translating the legacy response into the normalised `PaymentResult` interface that the rest of the application expects.

## Implementations

| Class | Role |
|-------|------|
| `LegacyPaymentGateway` | Adaptee — existing incompatible interface |
| `PaymentGateway` | Target interface (`charge`, `refund`) |
| `LegacyPaymentAdapter` | Adapter — wraps legacy, exposes target interface |
| `PaymentResult` | Normalised result DTO |

## Legacy → Normalised Key Mapping

| Legacy Key | Normalised Field |
|------------|-----------------|
| `resp_code` | `success` (equals `"00"`) |
| `txn_ref` | `transactionId` |
| `auth_no` | `authorizationCode` |

## REST Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/adapter/payments/charge` | Charge via adapted gateway |
| `POST` | `/api/adapter/payments/refund` | Refund via adapted gateway |
| `GET` | `/api/adapter/payments` | List payment records |

## Key Points
- The adapter is the *only* place that knows about legacy key names.
- Swapping to a new gateway only requires a new adapter — client code unchanged.
- Class adapter (extends) vs Object adapter (composes): this implementation uses **object composition** (preferred).

## Java 8 vs Java 21
No structural difference.
