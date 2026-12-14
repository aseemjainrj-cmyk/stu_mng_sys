package com.campus.dao;

import com.campus.util.DBConnection;

import java.sql.*;

public class AttendanceDAO {

    public boolean isAttendanceMarked(int registrationId) throws SQLException {
        String sql = "SELECT 1 FROM attendance WHERE registration_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, registrationId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public void markAttendance(int registrationId, boolean attended) throws SQLException {
        String sql = "INSERT INTO attendance (registration_id, attended) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, registrationId);
            ps.setBoolean(2, attended);
            ps.executeUpdate();
        }
    }

    public int countAttendedByEvent(int eventId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM attendance a JOIN registrations r ON a.registration_id = r.registration_id WHERE r.event_id=? AND a.attended=TRUE";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, eventId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }
}
