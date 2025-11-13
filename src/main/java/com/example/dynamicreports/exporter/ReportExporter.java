package com.example.dynamicreports.exporter;

import net.sf.jasperreports.engine.JasperPrint;

public interface ReportExporter {
    byte[] export(JasperPrint jasperPrint) throws Exception;
}