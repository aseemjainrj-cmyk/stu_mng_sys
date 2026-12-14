package com.campus.service;

import com.campus.dao.RegistrationDAO;
import com.campus.exception.DuplicateRegistrationException;
import com.campus.exception.EventNotFoundException;
import com.campus.exception.StudentNotFoundException;
import com.campus.model.Event;
import com.campus.model.Registration;
import com.campus.util.DBConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class RegistrationService {
    private final RegistrationDAO registrationDAO = new RegistrationDAO();
    private final EventService eventService = new EventService();
    private final StudentService studentService = new StudentService();
    private final WaitlistService waitlistService = new WaitlistService();

    public String registerForEvent(int eventId, String studentId)
            throws SQLException, EventNotFoundException, StudentNotFoundException, DuplicateRegistrationException {
        Event event = eventService.getEvent(eventId);
        studentService.getStudent(studentId);

        if ("CANCELLED".equalsIgnoreCase(event.getStatus())) {
            throw new IllegalStateException("Cannot register for a cancelled event.");
        }

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            try {
                if (registrationDAO.exists(conn, eventId, studentId)) {
                    throw new DuplicateRegistrationException("Student " + studentId + " is already registered or waitlisted for Event " + eventId);
                }

                int confirmedCount = registrationDAO.countConfirmed(conn, eventId);
                if (confirmedCount < event.getCapacity()) {
                    registrationDAO.insertRegistration(conn, eventId, studentId, "CONFIRMED");
                    conn.commit();
                    return "CONFIRMED";
                } else {
                    registrationDAO.insertRegistration(conn, eventId, studentId, "WAITLISTED");
                    int pos = waitlistService.enqueueStudent(conn, eventId, studentId);
                    conn.commit();
                    return "WAITLISTED (Queue Position: " + pos + ")";
                }
            } catch (Exception e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public String cancelRegistration(int eventId, String studentId) throws SQLException, EventNotFoundException {
        Event event = eventService.getEvent(eventId);
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            try {
                Registration reg = registrationDAO.getRegistration(conn, eventId, studentId);
                if (reg == null || "CANCELLED".equalsIgnoreCase(reg.getStatus())) {
                    throw new IllegalStateException("No active registration found for this student and event.");
                }

                String prevStatus = reg.getStatus();
                registrationDAO.updateStatus(conn, reg.getRegistrationId(), "CANCELLED");

                if ("WAITLISTED".equalsIgnoreCase(prevStatus)) {
                    waitlistService.removeFromWaitlist(conn, eventId, studentId);
                    conn.commit();
                    return "Waitlisted registration cancelled.";
                }

                String promotedStudent = null;
                int confirmedCount = registrationDAO.countConfirmed(conn, eventId);
                if (confirmedCount < event.getCapacity()) {
                    promotedStudent = waitlistService.promoteNextStudent(conn, eventId);
                }
                conn.commit();

                if (promotedStudent != null) {
                    return "Confirmed registration cancelled. Promoted student from waitlist: " + promotedStudent;
                }
                return "Confirmed registration cancelled. No eligible students in waitlist.";
            } catch (Exception e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public List<Registration> getEventRegistrations(int eventId) throws SQLException {
        return registrationDAO.getRegistrationsByEvent(eventId);
    }
}
