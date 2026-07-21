package com.example.designpatterns.behavioral.templatemethod.implementation;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Java 21: New report format using text blocks for JSON output.
 * Text blocks (Java 15+) allow readable multi-line strings without escaping.
 * This format is not available in the Java 8 module.
 */
public class JsonReportGenerator extends ReportGenerator {

    @Override
    protected String buildHeader(String title) {
        return """
                {
                  "report": {
                    "title": "%s",
                    "generatedAt": "%s",
                    "format": "JSON",
                """.formatted(title, LocalDateTime.now());
    }

    @Override
    protected String buildBody(Map<String, Object> data) {
        String fields = data.entrySet().stream()
                .map(e -> "      \"%s\": \"%s\"".formatted(e.getKey(), e.getValue()))
                .collect(Collectors.joining(",\n"));
        return """
                    "data": {
                %s
                    },
                """.formatted(fields);
    }

    @Override
    protected String buildFooter() {
        return """
                    "status": "COMPLETE"
                  }
                }
                """;
    }

    @Override
    public String getFormatName() { return "JSON"; }
}
