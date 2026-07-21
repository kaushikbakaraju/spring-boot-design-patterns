package com.example.designpatterns.structural.proxy.implementation;

import com.example.designpatterns.structural.proxy.model.Report;
import java.util.List;

public interface ReportService {
    Report findById(Long id, String requestingUserRole);
    List<Report> findAll(String requestingUserRole);
}
