package com.example.dynamicreports.model;

import java.util.Map;

public class ReportRequest {
    private String templatename;
    private String format;
    private Map<String,Object> parameters;

    public String getTemplatename() {
        return templatename;
    }
    public void setTemplatename(String templatename) {
        this.templatename = templatename;
    }
    public String getFormat() {
        return format;
    }   
    public void setFormat(String format) {
        this.format = format;
    }
    public Map<String, Object> getParameters() {
        return parameters;
    }
    public void setParameters(Map<String, Object> parameters) {
        this.parameters = parameters;
    }



    
}
