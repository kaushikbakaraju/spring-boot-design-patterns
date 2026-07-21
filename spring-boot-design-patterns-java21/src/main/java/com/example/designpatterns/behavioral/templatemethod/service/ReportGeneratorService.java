package com.example.designpatterns.behavioral.templatemethod.service;

import com.example.designpatterns.behavioral.templatemethod.dao.GeneratedReportRepository;
import com.example.designpatterns.behavioral.templatemethod.dto.ReportRequest;
import com.example.designpatterns.behavioral.templatemethod.implementation.*;
import com.example.designpatterns.behavioral.templatemethod.model.GeneratedReport;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import java.util.*;

@Service
public class ReportGeneratorService {
    private final GeneratedReportRepository repository;

    public ReportGeneratorService(GeneratedReportRepository repository) { this.repository = repository; }

    @PostConstruct
    public void seed() {
        if (repository.count() == 0) {
            Map<String, Object> data = new LinkedHashMap<>();
            data.put("Total Revenue", "$1,234,567"); data.put("New Customers", "342"); data.put("Orders", "1,890");
            generate(new ReportRequest() {{ setTitle("Monthly Sales Report"); setFormat("PDF"); setData(data); }});
            generate(new ReportRequest() {{ setTitle("Monthly Sales Report"); setFormat("CSV"); setData(data); }});
        }
    }

    @Transactional
    public GeneratedReport generate(ReportRequest request) {
        ReportGenerator generator = resolveGenerator(request.getFormat());
        Map<String, Object> data = request.getData() != null ? request.getData() : Collections.emptyMap();
        String content = generator.generate(request.getTitle(), data);
        return repository.save(new GeneratedReport(request.getTitle(), request.getFormat().toUpperCase(), content));
    }

    private ReportGenerator resolveGenerator(String format) {
        switch (format.toUpperCase()) {
            case "PDF":  return new PdfReportGenerator();
            case "CSV":  return new CsvReportGenerator();
            case "HTML": return new HtmlReportGenerator();
            default: throw new IllegalArgumentException("Unknown format: " + format);
        }
    }

    public List<GeneratedReport> findAll() { return repository.findAll(); }
    public List<GeneratedReport> findByFormat(String format) { return repository.findByFormat(format.toUpperCase()); }
    public List<String> availableFormats() { return Arrays.asList("PDF", "CSV", "HTML"); }
}
