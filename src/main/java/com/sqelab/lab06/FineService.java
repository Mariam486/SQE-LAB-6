package com.sqelab.lab06;

public interface FineService {

    int getUnpaidFine(String studentId);

    void addFine(String studentId, int amount);
}