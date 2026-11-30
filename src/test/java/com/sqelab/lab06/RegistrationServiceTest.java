package com.sqelab.lab06;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RegistrationServiceTest {

    private StudentRepository repository;
    private NotificationService notifier;
    private RegistrationService service;

    @BeforeEach
    void setUp() {
        repository = mock(StudentRepository.class);
        notifier = mock(NotificationService.class);
        service = new RegistrationService(repository, notifier);
    }

    @Test
    void studentWhoPaidFeeIsRegisteredAndNotified() {

        Student ayesha = new Student(
                "S1001", "Ayesha", "0300-1111111", true);

        when(repository.findById("S1001")).thenReturn(ayesha);

        boolean result = service.registerCourse("S1001", "CS101");

        assertTrue(result);

        verify(repository).saveRegistration("S1001", "CS101");

        verify(notifier).sendMessage(
                "0300-1111111",
                "You are registered for CS101");
    }

    @Test
    void unknownStudentIsRejected() {

        when(repository.findById("S9999")).thenReturn(null);

        IllegalArgumentException error = assertThrows(
                IllegalArgumentException.class,
                () -> service.registerCourse("S9999", "CS101"));

        assertEquals("Student not found", error.getMessage());

        verify(repository, never()).saveRegistration(
                anyString(), anyString());

        verifyNoInteractions(notifier);
    }

    @Test
    void studentWhoDidNotPayFeeIsRejected() {

        Student bilal = new Student(
                "S1002", "Bilal", "0300-2222222", false);

        when(repository.findById("S1002")).thenReturn(bilal);

        IllegalStateException error = assertThrows(
                IllegalStateException.class,
                () -> service.registerCourse("S1002", "CS101"));

        assertEquals("Fee not paid", error.getMessage());

        verify(repository, never()).saveRegistration(
                anyString(), anyString());

        verifyNoInteractions(notifier);
    }

    @Test
    void registrationSurvivesWhenTheMessageCannotBeSent() {

        Student ayesha = new Student(
                "S1001", "Ayesha", "0300-1111111", true);

        when(repository.findById("S1001")).thenReturn(ayesha);

        doThrow(new RuntimeException("SMS server down"))
                .when(notifier).sendMessage(anyString(), anyString());

        boolean result = service.registerCourse("S1001", "CS101");

        assertTrue(result);

        verify(repository).saveRegistration("S1001", "CS101");
    }
}
