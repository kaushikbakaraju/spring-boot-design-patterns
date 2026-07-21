package com.example.designpatterns.structural.proxy;

import com.example.designpatterns.common.exception.AccessDeniedException;
import com.example.designpatterns.structural.proxy.dao.ReportRepository;
import com.example.designpatterns.structural.proxy.implementation.ReportService;
import com.example.designpatterns.structural.proxy.implementation.ReportServiceProxy;
import com.example.designpatterns.structural.proxy.model.Report;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProxyTest {

    @Mock private ReportRepository repository;
    private ReportService proxy;

    @BeforeEach
    void setUp() {
        proxy = new ReportServiceProxy(repository);
    }

    @Test
    void adminCanAccessAnyReport() {
        Report report = new Report("Board Report", "EXEC", "Sensitive content", "ADMIN");
        when(repository.findById(1L)).thenReturn(Optional.of(report));
        assertDoesNotThrow(() -> proxy.findById(1L, "ADMIN"));
    }

    @Test
    void viewerCannotAccessManagerReport() {
        Report report = new Report("Manager Report", "HR", "Salary data", "MANAGER");
        when(repository.findById(1L)).thenReturn(Optional.of(report));
        assertThrows(AccessDeniedException.class, () -> proxy.findById(1L, "VIEWER"));
    }

    @Test
    void findAllFiltersBasedOnRole() {
        Report viewer = new Report("Public", "SALES", "Sales data", "VIEWER");
        Report admin = new Report("Private", "EXEC", "Board data", "ADMIN");
        when(repository.findAll()).thenReturn(Arrays.asList(viewer, admin));

        List<Report> visible = proxy.findAll("VIEWER");
        assertEquals(1, visible.size());
        assertEquals("Public", visible.get(0).getTitle());
    }

    @Test
    void analystCanAccessViewerAndAnalystReports() {
        Report viewerReport = new Report("Monthly", "SALES", "data", "VIEWER");
        Report analystReport = new Report("Quarterly", "FIN", "data", "ANALYST");
        Report adminReport = new Report("Board", "EXEC", "data", "ADMIN");
        when(repository.findAll()).thenReturn(Arrays.asList(viewerReport, analystReport, adminReport));

        List<Report> visible = proxy.findAll("ANALYST");
        assertEquals(2, visible.size());
    }
}
