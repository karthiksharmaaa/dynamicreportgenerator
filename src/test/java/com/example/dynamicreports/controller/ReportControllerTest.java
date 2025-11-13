package com.example.dynamicreports.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.dynamicreports.model.ReportRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.HashMap;
import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ReportControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGeneratePdfReportEndpoint() throws Exception {
        ReportRequest req = new ReportRequest();
        req.setTemplatename("sales_csv_report");
        req.setFormat("PDF");
        Map<String, Object> params = new HashMap<>();
        params.put("reportTitle", "Monthly Sales");
        params.put("reportMonth", "January");
        req.setParameters(params);

        mockMvc.perform(post("/api/reports/generate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Disposition", 
                        org.hamcrest.Matchers.containsString(".pdf")))
                .andExpect(content().contentType(MediaType.APPLICATION_PDF));
    }

    @Test
    void testGenerateExcelReportEndpoint() throws Exception {
        ReportRequest req = new ReportRequest();
        req.setTemplatename("sales_csv_report");
        req.setFormat("EXCEL");
        Map<String, Object> params = new HashMap<>();
        params.put("reportTitle", "Monthly Sales");
        params.put("reportMonth", "January");
        req.setParameters(params);
        mockMvc.perform(post("/api/reports/generate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(header().string("Content-Disposition", 
                        org.hamcrest.Matchers.containsString(".xlsx")))
                .andExpect(header().string("Content-Type",
                        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
    }

    @Test
    void testInvalidTemplate_ShouldReturnServerError() throws Exception {
        ReportRequest req = new ReportRequest();
        req.setTemplatename("invalid_template");
        req.setFormat("PDF");
        Map<String, Object> params = new HashMap<>();
        req.setParameters(params);
        mockMvc.perform(post("/api/reports/generate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().is5xxServerError());
    }
}
