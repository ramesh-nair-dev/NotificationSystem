package org.example.factory;

import org.example.channels.EmailChannel;
import org.example.channels.PushNotifcationChannel;
import org.example.channels.SmsChannel;
import org.example.interfaces.NotificationChannel;
import org.example.models.NotificationType;

public class NotificationChannelFactory {
    public static NotificationChannel getNotificationChannel(NotificationType type) {
        return switch (type) {
            case EMAIL -> new EmailChannel();
            case SMS -> new SmsChannel();
            case PUSH_NOTIFICATION -> new PushNotifcationChannel();
            default -> throw new IllegalArgumentException("Unsupported notification type: " + type);
        };
    }
}
