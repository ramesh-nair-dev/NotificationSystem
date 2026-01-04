package org.example.channels;

import org.example.interfaces.NotificationChannel;

public class EmailChannel implements NotificationChannel {
    @Override
    public boolean sendNotification(long userID, String message) {
        System.out.println("Sending Email to userID: " + userID + " with message: " + message);
        return true;
    }
}
