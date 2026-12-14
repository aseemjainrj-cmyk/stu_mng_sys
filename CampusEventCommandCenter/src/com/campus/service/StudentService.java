package com.campus.service;

import com.campus.dao.StudentDAO;
import com.campus.exception.StudentNotFoundException;
import com.campus.model.Student;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentService {
    private final StudentDAO studentDAO = new StudentDAO();
    private final Map<String, Student> studentCache = new HashMap<>();

    public void registerStudentRecord(Student student) throws SQLException {
        if (!student.getEmail().contains("@")) {
            throw new IllegalArgumentException("Invalid email address.");
        }
        studentDAO.createStudent(student);
        studentCache.put(student.getStudentId(), student);
    }

    public Student getStudent(String studentId) throws SQLException, StudentNotFoundException {
        if (studentCache.containsKey(studentId)) {
            return studentCache.get(studentId);
        }
        Student student = studentDAO.getStudentById(studentId);
        if (student == null) {
            throw new StudentNotFoundException("Student not found with ID: " + studentId);
        }
        studentCache.put(studentId, student);
        return student;
    }

    public List<Student> getAllStudents() throws SQLException {
        List<Student> students = studentDAO.getAllStudents();
        for (Student s : students) {
            studentCache.put(s.getStudentId(), s);
        }
        return students;
    }
}
