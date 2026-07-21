package com.example.designpatterns.structural.proxy.implementation;

import com.example.designpatterns.common.exception.AccessDeniedException;
import com.example.designpatterns.structural.proxy.dao.ReportRepository;
import com.example.designpatterns.structural.proxy.model.Report;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Proxy — intercepts access and enforces role-based authorization before delegating to real service.
 */
public class ReportServiceProxy implements ReportService {
    private final ReportService realService;
    private final List<String> ROLE_HIERARCHY = Arrays.asList("VIEWER", "ANALYST", "MANAGER", "ADMIN");

    public ReportServiceProxy(ReportRepository repository) {
        this.realService = new ReportServiceImpl(repository);
    }

    @Override
    public Report findById(Long id, String requestingRole) {
        Report report = realService.findById(id, requestingRole);
        checkAccess(requestingRole, report.getRequiredRole(), "report #" + id);
        return report;
    }

    @Override
    public List<Report> findAll(String requestingRole) {
        return realService.findAll(requestingRole).stream()
                .filter(r -> hasAccess(requestingRole, r.getRequiredRole()))
                .collect(Collectors.toList());
    }

    private void checkAccess(String userRole, String required, String resource) {
        if (!hasAccess(userRole, required)) throw new AccessDeniedException("Role " + userRole + " cannot access " + resource);
    }

    private boolean hasAccess(String userRole, String required) {
        int userLevel = ROLE_HIERARCHY.indexOf(userRole.toUpperCase());
        int reqLevel = ROLE_HIERARCHY.indexOf(required.toUpperCase());
        return userLevel >= reqLevel;
    }
}
