package com.sqelab.lab06;

public class RegistrationService {

    private final StudentRepository repository;
    private final NotificationService notifier;

    // Constructor injection
    public RegistrationService(StudentRepository repository,
                               NotificationService notifier) {
        this.repository = repository;
        this.notifier = notifier;
    }

    public boolean registerCourse(String studentId, String courseCode) {

        Student student = repository.findById(studentId);

        if (student == null) {
            throw new IllegalArgumentException("Student not found");
        }

        if (!student.isFeePaid()) {
            throw new IllegalStateException("Fee not paid");
        }

        repository.saveRegistration(studentId, courseCode);

        try {
            notifier.sendMessage(
                    student.getPhone(),
                    "You are registered for " + courseCode
            );
        } catch (RuntimeException e) {
            // Registration stays saved even if SMS fails
        }

        return true;
    }
}

