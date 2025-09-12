package com.example.fx2month2;

import java.io.Serializable;
import java.util.LinkedHashSet;

class Customer implements Serializable {
    private static final long serialVersionUID = 1L;

    private String customerId;
    private String name;
    private String email;
    private String phone;
    private LinkedHashSet<Activity<?>> activities;

    public Customer(String customerId, String name, String email, String phone) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.activities = new LinkedHashSet<>();
    }

    // Getters and Setters
    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public LinkedHashSet<Activity<?>> getActivities() { return activities; }

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }

    public void addActivity(Activity<?> activity) {
        activities.add(activity);
    }

    @Override
    public String toString() {
        return String.format("Müştəri: %s (ID: %s)\nE-poçt: %s\nTelefon: %s\nFəaliyyət sayı: %d",
                name, customerId, email, phone, activities.size());
    }
}