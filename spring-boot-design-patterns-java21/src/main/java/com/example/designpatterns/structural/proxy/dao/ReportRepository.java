package com.example.designpatterns.structural.proxy.dao;

import com.example.designpatterns.structural.proxy.model.Report;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {
    List<Report> findByRequiredRole(String role);
}
