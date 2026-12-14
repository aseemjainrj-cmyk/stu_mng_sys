package com.campus.model;

import java.sql.Timestamp;

public class WaitlistEntry {
    private int waitlistId;
    private int eventId;
    private String studentId;
    private int queuePosition;
    private Timestamp createdAt;

    public WaitlistEntry() {}

    public WaitlistEntry(int waitlistId, int eventId, String studentId, int queuePosition, Timestamp createdAt) {
        this.waitlistId = waitlistId;
        this.eventId = eventId;
        this.studentId = studentId;
        this.queuePosition = queuePosition;
        this.createdAt = createdAt;
    }

    public int getWaitlistId() { return waitlistId; }
    public void setWaitlistId(int waitlistId) { this.waitlistId = waitlistId; }
    public int getEventId() { return eventId; }
    public void setEventId(int eventId) { this.eventId = eventId; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public int getQueuePosition() { return queuePosition; }
    public void setQueuePosition(int queuePosition) { this.queuePosition = queuePosition; }
    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
