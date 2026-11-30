package com.sqelab.lab06;

public class LibraryService {

    private final BookRepository bookRepository;
    private final FineService fineService;
    private final NotificationService notifier;

    public LibraryService(BookRepository bookRepository,
                          FineService fineService,
                          NotificationService notifier) {
        this.bookRepository = bookRepository;
        this.fineService = fineService;
        this.notifier = notifier;
    }

    public boolean borrowBook(String studentId, String bookId) {

        if (fineService.getUnpaidFine(studentId) > 0) {
            throw new IllegalStateException("Unpaid fine exists");
        }

        if (!bookRepository.isAvailable(bookId)) {
            return false;
        }

        bookRepository.markBorrowed(bookId, studentId);
        notifier.sendMessage(studentId, "Book " + bookId + " issued");

        return true;
    }
}