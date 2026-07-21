package com.example.designpatterns.behavioral.templatemethod.dao;

import com.example.designpatterns.behavioral.templatemethod.model.GeneratedReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GeneratedReportRepository extends JpaRepository<GeneratedReport, Long> {
    List<GeneratedReport> findByFormat(String format);
}
