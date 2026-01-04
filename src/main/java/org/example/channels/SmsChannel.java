package org.example.channels;

import org.example.interfaces.NotificationChannel;

public class SmsChannel implements NotificationChannel {
    @Override
    public void sendNotification(long userID, String message) {
        System.out.println("Sending SMS to userID: " + userID + " with message: " + message);
        // Implementation for sending SMS notification
    }
}
