package com.sqelab.lab06;

// In a real system this sends an SMS
public interface NotificationService {

    void sendMessage(String recipient, String message);
}
