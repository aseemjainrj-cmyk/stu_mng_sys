package com.campus.model;

public class Student {
    private String studentId;
    private String name;
    private String email;
    private String phone;
    private String status;

    public Student() {}

    public Student(String studentId, String name, String email, String phone, String status) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.status = status;
    }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %s | Email: %s | Phone: %s | Status: %s",
                studentId, name, email, phone, status);
    }
}
