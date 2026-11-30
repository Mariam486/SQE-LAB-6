package com.sqelab.lab06;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LibraryServiceTest {

    private BookRepository bookRepository;
    private FineService fineService;
    private NotificationService notifier;
    private LibraryService service;

    @BeforeEach
    void setUp() {
        bookRepository = mock(BookRepository.class);
        fineService = mock(FineService.class);
        notifier = mock(NotificationService.class);

        service = new LibraryService(
                bookRepository, fineService, notifier);
    }

    @Test
    void studentWithUnpaidFineIsRejected() {
        when(fineService.getUnpaidFine("S1001")).thenReturn(500);

        assertThrows(IllegalStateException.class,
                () -> service.borrowBook("S1001", "B1"));

        verifyNoInteractions(bookRepository, notifier);
    }

    @Test
    void unavailableBookIsNotBorrowed() {
        when(fineService.getUnpaidFine("S1001")).thenReturn(0);
        when(bookRepository.isAvailable("B1")).thenReturn(false);

        boolean result = service.borrowBook("S1001", "B1");

        assertFalse(result);
        verify(bookRepository, never()).markBorrowed("B1", "S1001");
        verify(notifier, never()).sendMessage(anyString(), anyString());
    }

    @Test
    void availableBookIsBorrowedAndStudentIsNotified() {
        when(fineService.getUnpaidFine("S1001")).thenReturn(0);
        when(bookRepository.isAvailable("B1")).thenReturn(true);

        boolean result = service.borrowBook("S1001", "B1");

        assertTrue(result);
        verify(bookRepository).markBorrowed("B1", "S1001");
        verify(notifier).sendMessage("S1001", "Book B1 issued");
    }
}