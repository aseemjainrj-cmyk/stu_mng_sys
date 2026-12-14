package com.campus.model;

import java.sql.Date;
import java.sql.Time;

public class Event {
    private int eventId;
    private String title;
    private Date eventDate;
    private Time startTime;
    private Time endTime;
    private String venue;
    private int capacity;
    private String status;

    public Event() {}

    public Event(int eventId, String title, Date eventDate, Time startTime, Time endTime, String venue, int capacity, String status) {
        this.eventId = eventId;
        this.title = title;
        this.eventDate = eventDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.venue = venue;
        this.capacity = capacity;
        this.status = status;
    }

    public int getEventId() { return eventId; }
    public void setEventId(int eventId) { this.eventId = eventId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Date getEventDate() { return eventDate; }
    public void setEventDate(Date eventDate) { this.eventDate = eventDate; }
    public Time getStartTime() { return startTime; }
    public void setStartTime(Time startTime) { this.startTime = startTime; }
    public Time getEndTime() { return endTime; }
    public void setEndTime(Time endTime) { this.endTime = endTime; }
    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("ID: %d | %s | Date: %s | %s - %s | Venue: %s | Cap: %d | Status: %s",
                eventId, title, eventDate, startTime, endTime, venue, capacity, status);
    }
}
