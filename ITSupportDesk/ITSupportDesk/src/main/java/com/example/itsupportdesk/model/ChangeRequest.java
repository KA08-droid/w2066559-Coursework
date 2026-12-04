package com.example.ITSupportDesk.model;

public class ChangeRequest extends SupportRequest{
    private String riskLevel;

    public ChangeRequest() {
    }

    public ChangeRequest(Long id, String title,
                         String description,
                         Customer customer,
                         String riskLevel) {

        super(id, title, description, customer);
        this.riskLevel = riskLevel;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

    @Override
    public String getRequestSummary() {
        return "";
    }
}