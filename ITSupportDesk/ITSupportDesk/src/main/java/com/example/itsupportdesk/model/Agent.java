
package com.example.ITSupportDesk.model;

public class Agent {

    private Long id;
    private String name;
    private String email;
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

    // Generate the remaining getters and setters.
}