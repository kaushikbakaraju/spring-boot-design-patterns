package com.example.designpatterns.behavioral.templatemethod.implementation;

import java.util.Map;

/**
 * Template Method defines the skeleton. Subclasses fill in the format-specific steps.
 */
public abstract class ReportGenerator {

    public final String generate(String title, Map<String, Object> data) {
        String header = buildHeader(title);
        String body = buildBody(data);
        String footer = buildFooter();
        return assemble(header, body, footer);
    }

    protected abstract String buildHeader(String title);
    protected abstract String buildBody(Map<String, Object> data);
    protected abstract String buildFooter();
    protected abstract String getFormatName();

    protected String assemble(String header, String body, String footer) {
        return header + "\n" + body + "\n" + footer;
    }
}
