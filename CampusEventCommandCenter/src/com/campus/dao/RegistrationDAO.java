package com.campus.dao;

import com.campus.model.Registration;
import com.campus.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RegistrationDAO {

    public boolean exists(Connection conn, int eventId, String studentId) throws SQLException {
        String sql = "SELECT 1 FROM registrations WHERE event_id=? AND student_id=? AND status <> 'CANCELLED'";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, eventId);
            ps.setString(2, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public int countConfirmed(Connection conn, int eventId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM registrations WHERE event_id=? AND status='CONFIRMED'";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, eventId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }

    public int insertRegistration(Connection conn, int eventId, String studentId, String status) throws SQLException {
        String sql = "INSERT INTO registrations (event_id, student_id, status) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, eventId);
            ps.setString(2, studentId);
            ps.setString(3, status);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return -1;
    }

    public Registration getRegistration(Connection conn, int eventId, String studentId) throws SQLException {
        String sql = "SELECT * FROM registrations WHERE event_id=? AND student_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, eventId);
            ps.setString(2, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Registration(
                            rs.getInt("registration_id"),
                            rs.getInt("event_id"),
                            rs.getString("student_id"),
                            rs.getString("status"),
                            rs.getTimestamp("registered_at")
                    );
                }
            }
        }
        return null;
    }

    public Registration getRegistrationById(int registrationId) throws SQLException {
        String sql = "SELECT * FROM registrations WHERE registration_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, registrationId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Registration(
                            rs.getInt("registration_id"),
                            rs.getInt("event_id"),
                            rs.getString("student_id"),
                            rs.getString("status"),
                            rs.getTimestamp("registered_at")
                    );
                }
            }
        }
        return null;
    }

    public void updateStatus(Connection conn, int registrationId, String status) throws SQLException {
        String sql = "UPDATE registrations SET status=? WHERE registration_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, registrationId);
            ps.executeUpdate();
        }
    }

    public List<Registration> getRegistrationsByEvent(int eventId) throws SQLException {
        List<Registration> list = new ArrayList<>();
        String sql = "SELECT * FROM registrations WHERE event_id=? ORDER BY registration_id";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, eventId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Registration(
                            rs.getInt("registration_id"),
                            rs.getInt("event_id"),
                            rs.getString("student_id"),
                            rs.getString("status"),
                            rs.getTimestamp("registered_at")
                    ));
                }
            }
        }
        return list;
    }
}
