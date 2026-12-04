package com.example.ITSupportDesk.model;
public class ServiceRequest extends SupportRequest {

    private String requestedService;

    public ServiceRequest() {
    }

    public ServiceRequest(Long id, String title,
                          String description,
                          Customer customer,
                          String requestedService) {

        super(id, title, description, customer);
        this.requestedService = requestedService;
    }

    public String getRequestedService() {
        return requestedService;
    }

    public void setRequestedService(String requestedService) {
        this.requestedService = requestedService;
    }

    @Override
    public String getRequestSummary() {
        return "";
    }
}
