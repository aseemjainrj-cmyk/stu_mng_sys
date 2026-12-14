package com.campus.model;

import java.sql.Timestamp;

public class Registration {
    private int registrationId;
    private int eventId;
    private String studentId;
    private String status;
    private Timestamp registeredAt;

    public Registration() {}

    public Registration(int registrationId, int eventId, String studentId, String status, Timestamp registeredAt) {
        this.registrationId = registrationId;
        this.eventId = eventId;
        this.studentId = studentId;
        this.status = status;
        this.registeredAt = registeredAt;
    }

    public int getRegistrationId() { return registrationId; }
    public void setRegistrationId(int registrationId) { this.registrationId = registrationId; }
    public int getEventId() { return eventId; }
    public void setEventId(int eventId) { this.eventId = eventId; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Timestamp getRegisteredAt() { return registeredAt; }
    public void setRegisteredAt(Timestamp registeredAt) { this.registeredAt = registeredAt; }

    @Override
    public String toString() {
        return String.format("RegID: %d | EventID: %d | StudentID: %s | Status: %s",
                registrationId, eventId, studentId, status);
    }
}
