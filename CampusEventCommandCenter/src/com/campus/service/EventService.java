package com.campus.service;

import com.campus.dao.EventDAO;
import com.campus.exception.EventNotFoundException;
import com.campus.exception.VenueConflictException;
import com.campus.model.Event;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EventService {
    private final EventDAO eventDAO = new EventDAO();
    private final ConflictService conflictService = new ConflictService();
    private final Map<Integer, Event> eventCache = new HashMap<>();

    public int createEvent(Event event) throws SQLException, VenueConflictException {
        if (event.getCapacity() <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than zero.");
        }
        conflictService.validateNoConflict(event.getVenue(), event.getEventDate(), event.getStartTime(), event.getEndTime(), null);
        int id = eventDAO.createEvent(event);
        event.setEventId(id);
        event.setStatus("ACTIVE");
        eventCache.put(id, event);
        return id;
    }

    public void updateEvent(Event event) throws SQLException, EventNotFoundException, VenueConflictException {
        Event existing = getEvent(event.getEventId());
        if ("CANCELLED".equalsIgnoreCase(existing.getStatus())) {
            throw new IllegalStateException("Cannot update a cancelled event.");
        }
        conflictService.validateNoConflict(event.getVenue(), event.getEventDate(), event.getStartTime(), event.getEndTime(), event.getEventId());
        eventDAO.updateEvent(event);
        eventCache.put(event.getEventId(), event);
    }

    public void cancelEvent(int eventId) throws SQLException, EventNotFoundException {
        Event existing = getEvent(eventId);
        eventDAO.cancelEvent(eventId);
        existing.setStatus("CANCELLED");
        eventCache.put(eventId, existing);
    }

    public Event getEvent(int eventId) throws SQLException, EventNotFoundException {
        if (eventCache.containsKey(eventId)) {
            return eventCache.get(eventId);
        }
        Event event = eventDAO.getEventById(eventId);
        if (event == null) {
            throw new EventNotFoundException("Event not found with ID: " + eventId);
        }
        eventCache.put(eventId, event);
        return event;
    }

    public List<Event> getAllEvents() throws SQLException {
        List<Event> events = eventDAO.getAllEvents();
        for (Event e : events) {
            eventCache.put(e.getEventId(), e);
        }
        return events;
    }
}
