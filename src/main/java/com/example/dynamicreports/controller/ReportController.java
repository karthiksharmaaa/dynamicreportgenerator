package com.example.dynamicreports.controller;

import com.example.dynamicreports.model.ReportRequest;
import com.example.dynamicreports.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @PostMapping("/generate")
    public ResponseEntity<?> generateReport(@RequestBody ReportRequest request) {
        try {
            byte[] report = reportService.generateReport(request);

            String format = request.getFormat().toUpperCase();
            String fileExtension;
            String contentType;

            switch (format) {
                case "EXCEL":
                    fileExtension = "xlsx";
                    contentType = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
                    break;
                case "HTML":
                    fileExtension = "html";
                    contentType = MediaType.TEXT_HTML_VALUE;
                    break;
                case "PDF":
                default:
                    fileExtension = "pdf";
                    contentType = MediaType.APPLICATION_PDF_VALUE;
                    break;
            }

            String fileName = request.getTemplatename() + "." + fileExtension;

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, 
                            "attachment; filename=\"" + fileName + "\"")
                    .contentType(MediaType.parseMediaType(contentType))
                    .body(report);

        } catch (Exception e) {
            e.printStackTrace(); // for console debugging
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", e.getMessage()));
        }
    }
}
