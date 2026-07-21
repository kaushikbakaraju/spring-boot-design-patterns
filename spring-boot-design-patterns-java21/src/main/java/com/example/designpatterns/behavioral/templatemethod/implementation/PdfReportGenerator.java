package com.example.designpatterns.behavioral.templatemethod.implementation;

import java.util.Map;

public class PdfReportGenerator extends ReportGenerator {
    @Override
    protected String buildHeader(String title) {
        return "=== PDF REPORT ===" + "\nTitle: " + title + "\nGenerated: " + java.time.LocalDateTime.now();
    }
    @Override
    protected String buildBody(Map<String, Object> data) {
        StringBuilder sb = new StringBuilder("[CONTENT - PDF]\n");
        data.forEach((k, v) -> sb.append("  • ").append(k).append(": ").append(v).append("\n"));
        return sb.toString();
    }
    @Override
    protected String buildFooter() { return "=== END OF PDF REPORT ===\n[Digitally Signed: System]"; }
    @Override
    public String getFormatName() { return "PDF"; }
}
