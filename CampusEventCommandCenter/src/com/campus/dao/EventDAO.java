package com.campus.dao;

import com.campus.model.Event;
import com.campus.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EventDAO {

    public int createEvent(Event event) throws SQLException {
        String sql = "INSERT INTO events (title, event_date, start_time, end_time, venue, capacity, status) VALUES (?, ?, ?, ?, ?, ?, 'ACTIVE')";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, event.getTitle());
            ps.setDate(2, event.getEventDate());
            ps.setTime(3, event.getStartTime());
            ps.setTime(4, event.getEndTime());
            ps.setString(5, event.getVenue());
            ps.setInt(6, event.getCapacity());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return -1;
    }

    public void updateEvent(Event event) throws SQLException {
        String sql = "UPDATE events SET title=?, event_date=?, start_time=?, end_time=?, venue=?, capacity=? WHERE event_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, event.getTitle());
            ps.setDate(2, event.getEventDate());
            ps.setTime(3, event.getStartTime());
            ps.setTime(4, event.getEndTime());
            ps.setString(5, event.getVenue());
            ps.setInt(6, event.getCapacity());
            ps.setInt(7, event.getEventId());
            ps.executeUpdate();
        }
    }

    public void cancelEvent(int eventId) throws SQLException {
        String sql = "UPDATE events SET status='CANCELLED' WHERE event_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, eventId);
            ps.executeUpdate();
        }
    }

    public Event getEventById(int eventId) throws SQLException {
        String sql = "SELECT * FROM events WHERE event_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, eventId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    public List<Event> getAllEvents() throws SQLException {
        List<Event> list = new ArrayList<>();
        String sql = "SELECT * FROM events ORDER BY event_date, start_time";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    public List<Event> getActiveEventsByVenueAndDate(String venue, Date date) throws SQLException {
        List<Event> list = new ArrayList<>();
        String sql = "SELECT * FROM events WHERE venue=? AND event_date=? AND status <> 'CANCELLED'";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, venue);
            ps.setDate(2, date);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    private Event mapRow(ResultSet rs) throws SQLException {
        return new Event(
                rs.getInt("event_id"),
                rs.getString("title"),
                rs.getDate("event_date"),
                rs.getTime("start_time"),
                rs.getTime("end_time"),
                rs.getString("venue"),
                rs.getInt("capacity"),
                rs.getString("status")
        );
    }
}
