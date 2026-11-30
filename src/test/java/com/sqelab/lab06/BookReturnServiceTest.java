package com.sqelab.lab06;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BookReturnServiceTest {

    private BookRepository bookRepository;
    private FineService fineService;
    private NotificationService notifier;
    private BookReturnService service;

    // Planned tests:
    // 1. Return a book with no late days.
    // 2. Return a book late and record a fine.
    // 3. Do not record a fine when there are no late days.
    // 4. Reject negative late days.

    @BeforeEach
    void setUp() {
        bookRepository = mock(BookRepository.class);
        fineService = mock(FineService.class);
        notifier = mock(NotificationService.class);

        service = new BookReturnService(bookRepository, fineService, notifier);
    }

    @Test
    void returnBookOnTime() {
        service.returnBook("S1001", "B1", 0);

        verify(bookRepository).markReturned("B1");
        verify(fineService, never()).addFine(anyString(), anyInt());
        verify(notifier, never()).sendMessage(anyString(), anyString());
    }

    @Test
    void returnBookLateAndRecordFine() {
        service.returnBook("S1001", "B1", 3);

        verify(bookRepository).markReturned("B1");
        verify(fineService).addFine("S1001", 30);
        verify(notifier).sendMessage(eq("S1001"), contains("30"));
    }

    @Test
    void noFineForZeroLateDays() {
        service.returnBook("S1001", "B1", 0);

        verifyNoInteractions(fineService, notifier);
    }

    @Test
    void negativeLateDaysAreRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> service.returnBook("S1001", "B1", -1));

        verifyNoInteractions(bookRepository, fineService, notifier);
    }
}