package com.example.ITSupportDesk.model;

import java.time.LocalDateTime;

public abstract class SupportRequest {

    private Long id;
    private String title;
    private String description;
    private RequestStatus status;
    private Customer customer;
    private Agent assignedAgent;
    private LocalDateTime createdAt;

    public SupportRequest() {
        this.status = RequestStatus.OPEN;
        this.createdAt = LocalDateTime.now();
    }

    public SupportRequest(Long id, String title,
                          String description,
                          Customer customer) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.customer = customer;
        this.status = RequestStatus.OPEN;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public RequestStatus getStatus() {
        return status;
    }

    public void setStatus(RequestStatus status) {
        this.status = status;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Agent getAssignedAgent() {
        return assignedAgent;
    }

    public void setAssignedAgent(Agent assignedAgent) {
        this.assignedAgent = assignedAgent;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public abstract String getRequestSummary();
}