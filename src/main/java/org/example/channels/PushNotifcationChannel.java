package org.example.channels;

import org.example.interfaces.NotificationChannel;

public class PushNotifcationChannel implements NotificationChannel {
    @Override
    public void sendNotification(long userID, String message) {
        System.out.println("Sending Push Notification to userID: " + userID + " with message: " + message);
        // Implementation for sending push notification
    }
}
