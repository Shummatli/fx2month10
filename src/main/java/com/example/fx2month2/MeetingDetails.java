package com.example.fx2month2;

import java.util.ArrayList;
import java.util.List;

class MeetingDetails {
    private String location;
    private ArrayList<String> attendees; // ArrayList istifadəsi

    public MeetingDetails(String location, List<String> attendees) {
        this.location = location;
        this.attendees = new ArrayList<>(attendees);
    }

    public String getLocation() { return location; }
    public ArrayList<String> getAttendees() { return attendees; }

    @Override
    public String toString() {
        return String.format("Yer: %s, İştirakçılar: %s", location, String.join(", ", attendees));
    }
}