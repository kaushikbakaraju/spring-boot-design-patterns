package com.example.designpatterns.behavioral.templatemethod.implementation;

import java.util.Map;

public class HtmlReportGenerator extends ReportGenerator {
    @Override
    protected String buildHeader(String title) {
        return "<html><head><title>" + title + "</title></head><body><h1>" + title + "</h1><p>Generated: " + java.time.LocalDateTime.now() + "</p><table border='1'><tr><th>Field</th><th>Value</th></tr>";
    }
    @Override
    protected String buildBody(Map<String, Object> data) {
        StringBuilder sb = new StringBuilder();
        data.forEach((k, v) -> sb.append("<tr><td>").append(k).append("</td><td>").append(v).append("</td></tr>"));
        return sb.toString();
    }
    @Override
    protected String buildFooter() { return "</table></body></html>"; }
    @Override
    public String getFormatName() { return "HTML"; }
}
