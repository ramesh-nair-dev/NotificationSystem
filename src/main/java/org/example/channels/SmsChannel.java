package org.example.channels;

import org.example.interfaces.NotificationChannel;

public class SmsChannel implements NotificationChannel {
    @Override
    public boolean sendNotification(long userID, String message) {
        System.out.println("Sending SMS to userID: " + userID + " with message: " + message);
        return true;
    }
}
