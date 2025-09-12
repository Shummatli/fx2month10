package com.example.fx2month2;

enum ActivityType {
    CALL("Zəng"),
    EMAIL("E-poçt"),
    MEETING("Görüş");

    private String description;

    ActivityType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
