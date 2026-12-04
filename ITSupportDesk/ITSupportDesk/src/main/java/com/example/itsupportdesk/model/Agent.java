
package com.example.ITSupportDesk.model;

public class Agent {

    private Long id;
    private String name;
    private String email:
    private boolean available;

    public Agent() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Agent(Long id, String name, String email,
                 boolean available) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.available = available;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
