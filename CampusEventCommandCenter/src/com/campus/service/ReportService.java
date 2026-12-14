package com.campus.service;

import com.campus.dao.AttendanceDAO;
import com.campus.dao.RegistrationDAO;
import com.campus.exception.EventNotFoundException;
import com.campus.model.Event;
import com.campus.model.Registration;

import java.sql.SQLException;
import java.util.List;

public class ReportService {
    private final EventService eventService = new EventService();
    private final RegistrationDAO registrationDAO = new RegistrationDAO();
    private final AttendanceDAO attendanceDAO = new AttendanceDAO();

    public void markAttendance(int registrationId) throws SQLException {
        Registration reg = registrationDAO.getRegistrationById(registrationId);
        if (reg == null) {
            throw new IllegalArgumentException("Registration ID not found.");
        }
        if (!"CONFIRMED".equalsIgnoreCase(reg.getStatus())) {
            throw new IllegalStateException("Attendance can only be marked for CONFIRMED registrations.");
        }
        if (attendanceDAO.isAttendanceMarked(registrationId)) {
            throw new IllegalStateException("Attendance already marked for Registration ID: " + registrationId);
        }
        attendanceDAO.markAttendance(registrationId, true);
    }

    public void printEventReport(int eventId) throws SQLException, EventNotFoundException {
        Event event = eventService.getEvent(eventId);
        List<Registration> regs = registrationDAO.getRegistrationsByEvent(eventId);

        int confirmed = 0;
        int waitlisted = 0;
        int cancelled = 0;
        for (Registration r : regs) {
            if ("CONFIRMED".equalsIgnoreCase(r.getStatus())) confirmed++;
            else if ("WAITLISTED".equalsIgnoreCase(r.getStatus())) waitlisted++;
            else if ("CANCELLED".equalsIgnoreCase(r.getStatus())) cancelled++;
        }

        int attended = attendanceDAO.countAttendedByEvent(eventId);
        int absent = Math.max(0, confirmed - attended);
        double utilization = (event.getCapacity() > 0) ? (confirmed * 100.0 / event.getCapacity()) : 0.0;

        System.out.println("================ EVENT REPORT ================");
        System.out.println("Event ID         : " + event.getEventId());
        System.out.println("Title            : " + event.getTitle());
        System.out.println("Date & Time      : " + event.getEventDate() + " (" + event.getStartTime() + " - " + event.getEndTime() + ")");
        System.out.println("Venue            : " + event.getVenue());
        System.out.println("Status           : " + event.getStatus());
        System.out.println("Capacity         : " + event.getCapacity());
        System.out.println("Confirmed Seats  : " + confirmed);
        System.out.println("Waitlisted Count : " + waitlisted);
        System.out.println("Cancelled Count  : " + cancelled);
        System.out.println("Attended         : " + attended);
        System.out.println("Absent           : " + absent);
        System.out.printf("Seat Utilization : %.2f%%", utilization);
        System.out.println("==============================================");
    }
}
