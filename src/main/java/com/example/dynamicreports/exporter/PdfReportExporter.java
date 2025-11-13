package com.example.dynamicreports.exporter;

import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperPrint;

public class PdfReportExporter implements ReportExporter {

    @Override
    public byte[] export(JasperPrint jasperPrint) throws Exception {
        return JasperExportManager.exportReportToPdf(jasperPrint);
    }
}
