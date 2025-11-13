package com.example.dynamicreports.service;

import com.example.dynamicreports.model.ReportRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Map;

@SpringBootTest
class ReportServiceTest {

    @Autowired
    private ReportService reportService;

    @Test
    void testGeneratePdfReport_Success() throws Exception {
        ReportRequest req = new ReportRequest();
        req.setTemplatename("sales_csv_report");
        req.setFormat("PDF");
        req.setParameters(Map.of(
                "reportTitle", "Monthly Sales Report",
                "reportMonth", "January 2025"
        ));

        byte[] result = reportService.generateReport(req);

        assertNotNull(result, "Report bytes should not be null");
        assertTrue(result.length > 0, "Report content should not be empty");
    }

    @Test
    void testGenerateExcelReport_Success() throws Exception {
        ReportRequest req = new ReportRequest();
        req.setTemplatename("sales_csv_report");
        req.setFormat("EXCEL");
        req.setParameters(Map.of(
                "reportTitle", "Monthly Sales Report",
                "reportMonth", "January 2025"
        ));

        byte[] result = reportService.generateReport(req);

        assertNotNull(result);
        assertTrue(result.length > 0);
        // First bytes of XLSX files start with 'PK' (zip header)
        assertEquals('P', (char) result[0]);
        assertEquals('K', (char) result[1]);
    }

    @Test
    void testTemplateNotFound_ShouldThrowException() {
        ReportRequest req = new ReportRequest();
        req.setTemplatename("non_existing_template");
        req.setFormat("PDF");
        req.setParameters(Map.of());

        Exception ex = assertThrows(RuntimeException.class, () -> {
            reportService.generateReport(req);
        });
        assertTrue(ex.getMessage().contains("Template not found"));
    }
}
