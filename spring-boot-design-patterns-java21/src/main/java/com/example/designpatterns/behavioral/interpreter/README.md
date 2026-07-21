# Interpreter Pattern

## Intent
Given a language, define a representation for its grammar along with an interpreter that uses the representation to interpret sentences in the language.

## Business Domain
**Discount DSL** — a small domain-specific language for expressing discount rules in promotions. Rules are stored as strings in the DB and parsed at runtime.

## Grammar

```
expression ::= FIXED:<amount>
             | PERCENT:<percentage>
             | SEASONAL:<season>

season     ::= SUMMER | WINTER | BLACK_FRIDAY
```

## Examples

| Expression | Effect |
|------------|--------|
| `FIXED:25` | Subtract $25.00 flat |
| `PERCENT:15` | Subtract 15% |
| `SEASONAL:SUMMER` | Apply 12% seasonal discount |
| `SEASONAL:BLACK_FRIDAY` | Apply 30% discount |

## REST Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/interpreter/promotions` | Create a promotion with a DSL expression |
| `GET` | `/api/interpreter/promotions` | List promotions |
| `POST` | `/api/interpreter/promotions/{id}/apply` | Apply promotion to a base price |
| `POST` | `/api/interpreter/parse` | Parse and preview any expression |

## Key Points
- `DiscountExpressionParser.parse(String)` is the interpreter entry point.
- Each expression class implements `DiscountExpression.interpret(BigDecimal price)`.
- Best used for simple, stable grammars. Complex grammars should use a proper parser generator.

## Java 8 vs Java 21
No structural difference.
