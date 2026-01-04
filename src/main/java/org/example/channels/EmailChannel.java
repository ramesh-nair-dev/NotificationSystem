package org.example.channels;

import org.example.interfaces.NotificationChannel;

public class EmailChannel implements NotificationChannel {
    @Override
    public void sendNotification(long userID, String message) {
        System.out.println("Sending Email to userID: " + userID + " with message: " + message);
    }
}
