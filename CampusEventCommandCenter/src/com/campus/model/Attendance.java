package com.campus.model;

import java.sql.Timestamp;

public class Attendance {
    private int attendanceId;
    private int registrationId;
    private boolean attended;
    private Timestamp markedAt;

    public Attendance() {}

    public Attendance(int attendanceId, int registrationId, boolean attended, Timestamp markedAt) {
        this.attendanceId = attendanceId;
        this.registrationId = registrationId;
        this.attended = attended;
        this.markedAt = markedAt;
    }

    public int getAttendanceId() { return attendanceId; }
    public void setAttendanceId(int attendanceId) { this.attendanceId = attendanceId; }
    public int getRegistrationId() { return registrationId; }
    public void setRegistrationId(int registrationId) { this.registrationId = registrationId; }
    public boolean isAttended() { return attended; }
    public void setAttended(boolean attended) { this.attended = attended; }
    public Timestamp getMarkedAt() { return markedAt; }
    public void setMarkedAt(Timestamp markedAt) { this.markedAt = markedAt; }
}
