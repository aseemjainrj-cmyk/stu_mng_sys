package com.campus.service;

import com.campus.dao.EventDAO;
import com.campus.exception.VenueConflictException;
import com.campus.model.Event;

import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;
import java.util.List;

public class ConflictService {
    private final EventDAO eventDAO = new EventDAO();

    public void validateNoConflict(String venue, Date date, Time proposedStart, Time proposedEnd, Integer ignoreEventId)
            throws SQLException, VenueConflictException {
        if (!proposedStart.before(proposedEnd)) {
            throw new VenueConflictException("Start time must be strictly before end time.");
        }
        List<Event> existingEvents = eventDAO.getActiveEventsByVenueAndDate(venue, date);
        for (Event existing : existingEvents) {
            if (ignoreEventId != null && existing.getEventId() == ignoreEventId) {
                continue;
            }
            boolean overlaps = proposedStart.before(existing.getEndTime())
                    && existing.getStartTime().before(proposedEnd);
            if (overlaps) {
                throw new VenueConflictException("Venue conflict with Event ID " + existing.getEventId()
                        + " (" + existing.getTitle() + " from " + existing.getStartTime() + " to " + existing.getEndTime() + ")");
            }
        }
    }
}
