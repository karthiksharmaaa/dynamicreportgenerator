package com.example.dynamicreports.exporter;

import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimpleXlsxReportConfiguration;

import java.io.ByteArrayOutputStream;

public class ExcelReportExporter implements ReportExporter {
@Override
public byte[] export(JasperPrint jasperPrint) throws Exception {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    JRXlsxExporter exporter = new JRXlsxExporter();
    exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
    exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(out));

    SimpleXlsxReportConfiguration config = new SimpleXlsxReportConfiguration();
    config.setOnePagePerSheet(false);
    config.setDetectCellType(true);
    config.setCollapseRowSpan(false);
    config.setIgnoreGraphics(true);
    config.setIgnorePageMargins(true);
    config.setWhitePageBackground(false);   // ✅ Key line
    exporter.setConfiguration(config);

    exporter.exportReport();
    return out.toByteArray();
}

}
