package com.example.designpatterns.behavioral.templatemethod.implementation;

import java.util.Map;

public class CsvReportGenerator extends ReportGenerator {
    @Override
    protected String buildHeader(String title) {
        return "# CSV Report: " + title + "\n# Generated: " + java.time.LocalDateTime.now() + "\nField,Value";
    }
    @Override
    protected String buildBody(Map<String, Object> data) {
        StringBuilder sb = new StringBuilder();
        data.forEach((k, v) -> sb.append(k).append(",").append(v).append("\n"));
        return sb.toString();
    }
    @Override
    protected String buildFooter() { return "# End of CSV Report"; }
    @Override
    public String getFormatName() { return "CSV"; }
}
