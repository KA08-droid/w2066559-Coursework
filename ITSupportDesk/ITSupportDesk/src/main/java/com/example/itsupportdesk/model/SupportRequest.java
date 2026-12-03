package com.example.ITSupportDesk.model;

import java.time.LocalDateTime;

public class SupportRequest {

    private Long id;
    private String title;
    private String description;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    private RequestStatus status;
    private Customer customer;
    private Agent assignedAgent;
    private LocalDateTime createdAt;

    public SupportRequest() {
        this.status = RequestStatus.OPEN;
        this.createdAt = LocalDateTime.now();
    }


}

