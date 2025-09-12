package com.example.fx2month2;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

class Activity<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    private ActivityType type;
    private LocalDateTime timestamp;
    private String description;
    private T details; // Generic detail məlumatı
    private String customerId;

    public Activity(ActivityType type, String description, T details, String customerId) {
        this.type = type;
        this.timestamp = LocalDateTime.now();
        this.description = description;
        this.details = details;
        this.customerId = customerId;
    }

    // Getters and Setters
    public ActivityType getType() { return type; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getDescription() { return description; }
    public T getDetails() { return details; }
    public String getCustomerId() { return customerId; }

    public void setDescription(String description) { this.description = description; }
    public void setDetails(T details) { this.details = details; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Activity<?> activity = (Activity<?>) obj;
        return Objects.equals(type, activity.type) &&
                Objects.equals(timestamp, activity.timestamp) &&
                Objects.equals(customerId, activity.customerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, timestamp, customerId);
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
        return String.format("[%s] %s - %s: %s (Təfərrüat: %s)",
                timestamp.format(formatter),
                type.getDescription(),
                customerId,
                description,
                details != null ? details.toString() : "Yoxdur");
    }
}
