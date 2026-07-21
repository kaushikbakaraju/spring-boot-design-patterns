package com.example.designpatterns.structural.proxy.service;

import com.example.designpatterns.structural.proxy.dao.ReportRepository;
import com.example.designpatterns.structural.proxy.implementation.ReportService;
import com.example.designpatterns.structural.proxy.implementation.ReportServiceProxy;
import com.example.designpatterns.structural.proxy.model.Report;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.List;

@Service
public class ProxyReportService {
    private final ReportRepository repository;
    private final ReportService proxy;

    public ProxyReportService(ReportRepository repository) {
        this.repository = repository;
        this.proxy = new ReportServiceProxy(repository);
    }

    @PostConstruct
    public void seed() {
        if (repository.count() == 0) {
            repository.save(new Report("Monthly Sales Summary", "SALES", "Total sales: $1.2M...", "VIEWER"));
            repository.save(new Report("Quarterly Financial Report", "FINANCE", "Revenue: $3.8M, EBITDA: $892K...", "ANALYST"));
            repository.save(new Report("Board Compensation Report", "HR", "CEO: $2.1M, CTO: $1.8M...", "MANAGER"));
            repository.save(new Report("Security Audit Log", "SECURITY", "All system accesses logged...", "ADMIN"));
        }
    }

    public Report findById(Long id, String role) { return proxy.findById(id, role); }
    public List<Report> findAll(String role) { return proxy.findAll(role); }
    public List<Report> listAllAdmin() { return repository.findAll(); }
}
