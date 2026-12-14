package com.campus.dao;

import com.campus.model.WaitlistEntry;

import java.sql.*;
import java.util.LinkedList;
import java.util.Queue;

public class WaitlistDAO {

    public int getNextPosition(Connection conn, int eventId) throws SQLException {
        String sql = "SELECT COALESCE(MAX(queue_position), 0) + 1 FROM waitlist WHERE event_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, eventId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 1;
    }

    public void addWaitlistEntry(Connection conn, int eventId, String studentId, int position) throws SQLException {
        String sql = "INSERT INTO waitlist (event_id, student_id, queue_position) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, eventId);
            ps.setString(2, studentId);
            ps.setInt(3, position);
            ps.executeUpdate();
        }
    }

    public Queue<WaitlistEntry> getWaitlistQueue(Connection conn, int eventId) throws SQLException {
        Queue<WaitlistEntry> queue = new LinkedList<>();
        String sql = "SELECT * FROM waitlist WHERE event_id=? ORDER BY queue_position ASC";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, eventId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    queue.offer(new WaitlistEntry(
                            rs.getInt("waitlist_id"),
                            rs.getInt("event_id"),
                            rs.getString("student_id"),
                            rs.getInt("queue_position"),
                            rs.getTimestamp("created_at")
                    ));
                }
            }
        }
        return queue;
    }

    public void removeWaitlistEntry(Connection conn, int waitlistId) throws SQLException {
        String sql = "DELETE FROM waitlist WHERE waitlist_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, waitlistId);
            ps.executeUpdate();
        }
    }

    public void removeByEventAndStudent(Connection conn, int eventId, String studentId) throws SQLException {
        String sql = "DELETE FROM waitlist WHERE event_id=? AND student_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, eventId);
            ps.setString(2, studentId);
            ps.executeUpdate();
        }
    }
}
