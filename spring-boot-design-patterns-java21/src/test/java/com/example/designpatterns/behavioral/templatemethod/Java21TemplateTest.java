package com.example.designpatterns.behavioral.templatemethod;

import com.example.designpatterns.behavioral.templatemethod.implementation.JsonReportGenerator;
import com.example.designpatterns.behavioral.templatemethod.implementation.ReportGenerator;
import org.junit.jupiter.api.Test;
import java.util.LinkedHashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class Java21TemplateTest {

    @Test
    void jsonReportGeneratedWithTextBlocks() {
        ReportGenerator gen = new JsonReportGenerator();
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("Revenue", "$1,000,000");
        data.put("Orders", 500);

        String output = gen.generate("Q4 Report", data);
        assertTrue(output.contains("\"title\": \"Q4 Report\""));
        assertTrue(output.contains("\"Revenue\""));
        assertTrue(output.contains("\"status\": \"COMPLETE\""));
    }

    @Test
    void jsonIsValidJsonStructure() {
        ReportGenerator gen = new JsonReportGenerator();
        String output = gen.generate("Test", Map.of("key", "value"));
        assertTrue(output.startsWith("{"));
        assertTrue(output.trim().endsWith("}"));
    }
}
