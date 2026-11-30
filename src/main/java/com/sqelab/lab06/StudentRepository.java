package com.sqelab.lab06;

// In a real system this talks to a database
public interface StudentRepository {

    Student findById(String studentId);

    void saveRegistration(String studentId, String courseCode);
}
