package org.example.utils;

import org.example.exceptions.InvalidMessageContent;
import org.example.exceptions.InvalidNotificationChannelType;
import org.example.exceptions.InvalidUserIdException;
import org.example.models.NotificationChannelType;

public class NotificationUtils {
    public static void checkValidNotificationChannelType(NotificationChannelType notificationChannelType) {
        if (notificationChannelType == null) {
            throw new InvalidNotificationChannelType("Invalid Notification Type");
        }
    }

    public static void checkValidUSerId(long userId) {
        if (userId <= 0) {
            throw new InvalidUserIdException("Invalid User Id");
        }
    }

    public static void checkValidMessage(String message) {
        if (message == null || message.trim().isEmpty()) {
            throw new InvalidMessageContent("Message content cannot be null or empty");
        }
    }
}
