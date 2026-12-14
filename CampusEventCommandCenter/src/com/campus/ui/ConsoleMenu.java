package com.campus.ui;

import com.campus.model.Event;
import com.campus.model.Registration;
import com.campus.model.Student;
import com.campus.service.EventService;
import com.campus.service.RegistrationService;
import com.campus.service.ReportService;
import com.campus.service.StudentService;
import com.campus.util.InputHelper;

import java.sql.Date;
import java.sql.Time;
import java.util.List;

public class ConsoleMenu {
    private static final EventService eventService = new EventService();
    private static final StudentService studentService = new StudentService();
    private static final RegistrationService registrationService = new RegistrationService();
    private static final ReportService reportService = new ReportService();

    public static void main(String[] args) {
        while (true) {
            System.out.println("=== CAMPUS EVENT COMMAND CENTER ===");
            System.out.println("1. Create Event");
            System.out.println("2. View All Events");
            System.out.println("3. Update Event");
            System.out.println("4. Cancel Event");
            System.out.println("5. Add Student");
            System.out.println("6. View All Students");
            System.out.println("7. Register Student for Event");
            System.out.println("8. Cancel Student Registration");
            System.out.println("9. View Event Registrations");
            System.out.println("10. Mark Attendance");
            System.out.println("11. Generate Event Report");
            System.out.println("0. Exit");

            int choice = InputHelper.readInt("Select an option: ");
            try {
                switch (choice) {
                    case 1:
                        createEventFlow();
                        break;
                    case 2:
                        viewEventsFlow();
                        break;
                    case 3:
                        updateEventFlow();
                        break;
                    case 4:
                        cancelEventFlow();
                        break;
                    case 5:
                        addStudentFlow();
                        break;
                    case 6:
                        viewStudentsFlow();
                        break;
                    case 7:
                        registerStudentFlow();
                        break;
                    case 8:
                        cancelRegistrationFlow();
                        break;
                    case 9:
                        viewRegistrationsFlow();
                        break;
                    case 10:
                        markAttendanceFlow();
                        break;
                    case 11:
                        generateReportFlow();
                        break;
                    case 0:
                        System.out.println("Exiting Campus Event Command Center.");
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void createEventFlow() throws Exception {
        String title = InputHelper.readString("Event Title: ");
        Date date = InputHelper.readDate("Event Date (YYYY-MM-DD): ");
        Time start = InputHelper.readTime("Start Time (HH:MM): ");
        Time end = InputHelper.readTime("End Time (HH:MM): ");
        String venue = InputHelper.readString("Venue: ");
        int capacity = InputHelper.readInt("Capacity: ");

        Event event = new Event(0, title, date, start, end, venue, capacity, "ACTIVE");
        int id = eventService.createEvent(event);
        System.out.println("Event created successfully with ID: " + id);
    }

    private static void viewEventsFlow() throws Exception {
        List<Event> events = eventService.getAllEvents();
        if (events.isEmpty()) {
            System.out.println("No events found.");
            return;
        }
        for (Event e : events) {
            System.out.println(e);
        }
    }

    private static void updateEventFlow() throws Exception {
        int id = InputHelper.readInt("Enter Event ID to update: ");
        Event existing = eventService.getEvent(id);
        String title = InputHelper.readString("New Title (" + existing.getTitle() + "): ");
        Date date = InputHelper.readDate("New Date (YYYY-MM-DD): ");
        Time start = InputHelper.readTime("New Start Time (HH:MM): ");
        Time end = InputHelper.readTime("New End Time (HH:MM): ");
        String venue = InputHelper.readString("New Venue (" + existing.getVenue() + "): ");
        int capacity = InputHelper.readInt("New Capacity (" + existing.getCapacity() + "): ");

        existing.setTitle(title);
        existing.setEventDate(date);
        existing.setStartTime(start);
        existing.setEndTime(end);
        existing.setVenue(venue);
        existing.setCapacity(capacity);
        eventService.updateEvent(existing);
        System.out.println("Event updated successfully.");
    }

    private static void cancelEventFlow() throws Exception {
        int id = InputHelper.readInt("Enter Event ID to cancel: ");
        eventService.cancelEvent(id);
        System.out.println("Event cancelled successfully.");
    }

    private static void addStudentFlow() throws Exception {
        String studentId = InputHelper.readString("Student ID: ");
        String name = InputHelper.readString("Student Name: ");
        String email = InputHelper.readString("Email: ");
        String phone = InputHelper.readString("Phone: ");
        studentService.registerStudentRecord(new Student(studentId, name, email, phone, "ACTIVE"));
        System.out.println("Student record added.");
    }

    private static void viewStudentsFlow() throws Exception {
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private static void registerStudentFlow() throws Exception {
        int eventId = InputHelper.readInt("Event ID: ");
        String studentId = InputHelper.readString("Student ID: ");
        String result = registrationService.registerForEvent(eventId, studentId);
        System.out.println("Registration Status: " + result);
    }

    private static void cancelRegistrationFlow() throws Exception {
        int eventId = InputHelper.readInt("Event ID: ");
        String studentId = InputHelper.readString("Student ID: ");
        String result = registrationService.cancelRegistration(eventId, studentId);
        System.out.println(result);
    }

    private static void viewRegistrationsFlow() throws Exception {
        int eventId = InputHelper.readInt("Event ID: ");
        List<Registration> list = registrationService.getEventRegistrations(eventId);
        if (list.isEmpty()) {
            System.out.println("No registrations found for this event.");
            return;
        }
        for (Registration r : list) {
            System.out.println(r);
        }
    }

    private static void markAttendanceFlow() throws Exception {
        int regId = InputHelper.readInt("Enter Registration ID: ");
        reportService.markAttendance(regId);
        System.out.println("Attendance marked successfully.");
    }

    private static void generateReportFlow() throws Exception {
        int eventId = InputHelper.readInt("Enter Event ID: ");
        reportService.printEventReport(eventId);
    }
}
