package com.example.starframe;

public class AdminUser {
    private String name;
    private String email;
    private String reportIssue;
    private boolean hasReport;

    public AdminUser(String name, String email, String reportIssue, boolean hasReport) {
        this.name = name;
        this.email = email;
        this.reportIssue = reportIssue;
        this.hasReport = hasReport;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getReportIssue() { return reportIssue; }
    public boolean hasReport() { return hasReport; }
}
