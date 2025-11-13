package com.example.dynamicreports.service;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;
import com.example.dynamicreports.exporter.*;
import com.example.dynamicreports.model.ReportRequest;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRCsvDataSource;

@Service
public class ReportService {
    
     public byte[] generateReport(ReportRequest request) throws Exception {
        String templatePath = "/templates/" + request.getTemplatename() + ".jrxml";
        InputStream templateStream = getClass().getResourceAsStream(templatePath);

        if (templateStream == null) {
            throw new RuntimeException("Template not found: " + request.getTemplatename());
        }

        JasperReport jasperReport = JasperCompileManager.compileReport(templateStream);
       Map<String, Object> parameters = new HashMap<>();
       if (request.getParameters() != null) {
        parameters.putAll(request.getParameters());
           }        // Simulate DB or data source — replace with actual connection or data adapter
        InputStream csvStream = getClass().getResourceAsStream("/data/sales_data.csv");
        if (csvStream == null) {
        throw new RuntimeException("CSV file not found in /resources/data/");
        }
        JRCsvDataSource csvDataSource = new JRCsvDataSource(csvStream);
        csvDataSource.setUseFirstRowAsHeader(true); // Use header row for field names
        csvDataSource.setFieldDelimiter(',');       // Default comma
        csvDataSource.setRecordDelimiter("\n");     // New line per record

    // Fill the report
    JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, csvDataSource);

        // Export based on format
        ReportExporter exporter;
        switch (request.getFormat().toUpperCase()) {
            case "EXCEL":
                exporter = new ExcelReportExporter();
                break;
             case "HTML":
             exporter = new HtmlReportExporter();
              break;
            case "PDF":
            default:
                exporter = new PdfReportExporter();
                break;
        }

        return exporter.export(jasperPrint);
    }




}
