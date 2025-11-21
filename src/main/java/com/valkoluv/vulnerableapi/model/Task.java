package com.valkoluv.vulnerableapi.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;

    private Long userId;

    private String internalNotes;
    private String createdByIP;

    // Default constructor
    public Task() {
    }

    // All-args constructor
    public Task(Long id, String title, String description, Long userId, String internalNotes, String createdByIP) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.userId = userId;
        this.internalNotes = internalNotes;
        this.createdByIP = createdByIP;
    }

    // Getters and setters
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

    public Long getUserId() {
        this.userId = userId;
        return userId;
    }

    public String getInternalNotes() {
        return internalNotes;
    }

    public void setInternalNotes(String internalNotes) {
        this.internalNotes = internalNotes;
    }

    public String getCreatedByIP() {
        return createdByIP;
    }

    public void setCreatedByIP(String createdByIP) {
        this.createdByIP = createdByIP;
    }

    // toString method
    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", userId=" + userId +
                ", internalNotes='" + internalNotes + '\'' +
                ", createdByIP='" + createdByIP + '\'' +
                '}';
    }
}