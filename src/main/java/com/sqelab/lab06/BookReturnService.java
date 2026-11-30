package com.sqelab.lab06;

public class BookReturnService {

    private final BookRepository bookRepository;
    private final FineService fineService;
    private final NotificationService notifier;

    public BookReturnService(BookRepository bookRepository,
                             FineService fineService,
                             NotificationService notifier) {
        this.bookRepository = bookRepository;
        this.fineService = fineService;
        this.notifier = notifier;
    }

    public void returnBook(String studentId, String bookId, int daysLate) {

        if (daysLate < 0) {
            throw new IllegalArgumentException("Days late cannot be negative");
        }

        bookRepository.markReturned(bookId);

        if (daysLate > 0) {
            int fine = daysLate * 10;
            fineService.addFine(studentId, fine);
            notifier.sendMessage(studentId, "Your late return fine is Rs. " + fine);
        }
    }
}