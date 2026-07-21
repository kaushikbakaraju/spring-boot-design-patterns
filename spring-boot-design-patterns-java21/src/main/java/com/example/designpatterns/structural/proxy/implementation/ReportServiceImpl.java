package com.example.designpatterns.structural.proxy.implementation;

import com.example.designpatterns.common.exception.NotFoundException;
import com.example.designpatterns.structural.proxy.dao.ReportRepository;
import com.example.designpatterns.structural.proxy.model.Report;
import java.util.List;

public class ReportServiceImpl implements ReportService {
    private final ReportRepository repository;

    public ReportServiceImpl(ReportRepository repository) { this.repository = repository; }

    @Override
    public Report findById(Long id, String role) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Report not found: " + id));
    }

    @Override
    public List<Report> findAll(String role) { return repository.findAll(); }
}
