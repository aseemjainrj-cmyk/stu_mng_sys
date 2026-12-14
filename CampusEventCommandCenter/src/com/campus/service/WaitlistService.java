package com.campus.service;

import com.campus.dao.RegistrationDAO;
import com.campus.dao.WaitlistDAO;
import com.campus.model.Registration;
import com.campus.model.WaitlistEntry;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Queue;

public class WaitlistService {
    private final WaitlistDAO waitlistDAO = new WaitlistDAO();
    private final RegistrationDAO registrationDAO = new RegistrationDAO();

    public int enqueueStudent(Connection conn, int eventId, String studentId) throws SQLException {
        int pos = waitlistDAO.getNextPosition(conn, eventId);
        waitlistDAO.addWaitlistEntry(conn, eventId, studentId, pos);
        return pos;
    }

    public String promoteNextStudent(Connection conn, int eventId) throws SQLException {
        Queue<WaitlistEntry> queue = waitlistDAO.getWaitlistQueue(conn, eventId);
        while (!queue.isEmpty()) {
            WaitlistEntry next = queue.poll();
            waitlistDAO.removeWaitlistEntry(conn, next.getWaitlistId());
            Registration reg = registrationDAO.getRegistration(conn, eventId, next.getStudentId());
            if (reg != null && "WAITLISTED".equalsIgnoreCase(reg.getStatus())) {
                registrationDAO.updateStatus(conn, reg.getRegistrationId(), "CONFIRMED");
                return next.getStudentId();
            }
        }
        return null;
    }

    public void removeFromWaitlist(Connection conn, int eventId, String studentId) throws SQLException {
        waitlistDAO.removeByEventAndStudent(conn, eventId, studentId);
    }
}
