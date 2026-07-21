package com.example.designpatterns.behavioral.templatemethod.dto;

import jakarta.validation.constraints.NotBlank;
import java.util.Map;

public class ReportRequest {
    @NotBlank private String title;
    @NotBlank private String format;
    private Map<String, Object> data;

    public ReportRequest() {}
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getFormat() { return format; }
    public void setFormat(String format) { this.format = format; }
    public Map<String, Object> getData() { return data; }
    public void setData(Map<String, Object> data) { this.data = data; }
}
