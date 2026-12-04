package com.example.ITSupportDesk.model;

public class Incident extends SupportRequest {

    private String severity;

    public Incident() {
    }

    public Incident(Long id, String title,
                    String description,
                    Customer customer,
                    String severity) {

        super(id, title, description, customer);
        this.severity = severity;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    @Override
    public String getRequestSummary() {
        return "Incident: " + getTitle()
                + " | Severity: " + severity;
    }
}