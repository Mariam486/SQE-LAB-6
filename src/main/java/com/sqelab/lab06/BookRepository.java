package com.sqelab.lab06;

public interface BookRepository {

    boolean isAvailable(String bookId);

    void markBorrowed(String bookId, String studentId);

    void markReturned(String bookId);
}