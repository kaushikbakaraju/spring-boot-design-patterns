# Template Method Pattern

## Intent
Define the skeleton of an algorithm in an operation, deferring some steps to subclasses. Template Method lets subclasses redefine certain steps of an algorithm without changing the algorithm's structure.

## Business Domain
**Report Generation** — generating a report always follows the same steps: build header, build body, build footer, assemble. The output format (PDF, CSV, HTML, JSON) varies per subclass while the sequence is fixed in the abstract class.

## Implementations

| Subclass | Format | Notable Feature |
|----------|--------|-----------------|
| `PdfReportGenerator` | PDF (simulated) | Bold header, table-like body |
| `CsvReportGenerator` | CSV | Comma-separated, header row |
| `HtmlReportGenerator` | HTML | `<table>` tags |
| `JsonReportGenerator` *(Java 21)* | JSON | Uses text blocks |

## REST Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/template-method/reports/generate` | Generate report (body: `{format: PDF|CSV|HTML|JSON, title, data}`) |
| `GET` | `/api/template-method/reports` | List generated report records |

## Key Points
- `ReportGenerator.generate()` is `final` — the algorithm structure cannot be overridden.
- Each hook method (`buildHeader`, `buildBody`, `buildFooter`) is `protected abstract`.
- Hollywood Principle: "Don't call us, we'll call you" — the template calls subclass hooks, not vice versa.

## Java 8 vs Java 21
- Java 21 adds `JsonReportGenerator` which implements the three hook methods using **text blocks** (triple-quoted strings). This produces readable multi-line JSON without manual string concatenation, demonstrating how Java 21 text blocks improve code clarity in template method hooks.
