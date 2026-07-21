package com.example.designpatterns.behavioral.templatemethod;

import com.example.designpatterns.behavioral.templatemethod.implementation.*;
import org.junit.jupiter.api.Test;
import java.util.LinkedHashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class TemplateMethodTest {
    private Map<String, Object> testData() {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("Revenue", "$1,000,000");
        data.put("Orders", "500");
        return data;
    }

    @Test
    void pdfContainsPdfMarkers() {
        ReportGenerator gen = new PdfReportGenerator();
        String output = gen.generate("Test Report", testData());
        assertTrue(output.contains("PDF REPORT"));
        assertTrue(output.contains("Test Report"));
        assertTrue(output.contains("Revenue"));
    }

    @Test
    void csvContainsCsvFormat() {
        ReportGenerator gen = new CsvReportGenerator();
        String output = gen.generate("Test Report", testData());
        assertTrue(output.contains("Field,Value"));
        assertTrue(output.contains("Revenue,$1,000,000"));
    }

    @Test
    void htmlContainsHtmlTags() {
        ReportGenerator gen = new HtmlReportGenerator();
        String output = gen.generate("Test Report", testData());
        assertTrue(output.contains("<html>"));
        assertTrue(output.contains("<table"));
        assertTrue(output.contains("</html>"));
    }

    @Test
    void allGeneratorsProduceNonEmptyOutput() {
        Map<String, Object> data = testData();
        for (ReportGenerator gen : new ReportGenerator[]{new PdfReportGenerator(), new CsvReportGenerator(), new HtmlReportGenerator()}) {
            String output = gen.generate("Report", data);
            assertNotNull(output);
            assertFalse(output.isEmpty());
        }
    }
}
