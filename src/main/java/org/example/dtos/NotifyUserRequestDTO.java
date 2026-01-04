package org.example.dtos;

import org.example.models.NotificationChannelType;

public class NotifyUserRequestDTO {
    private long userID;
    private String message;
    private NotificationChannelType notificationChannelType;

    public long getUserID() {
        return userID;
    }

    public void setUserID(long userID) {
        this.userID = userID;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public NotificationChannelType getNotificationChannelTypeType() {
        return notificationChannelType;
    }

    public void setNotificationChannelType(NotificationChannelType notificationChannelType) {
        this.notificationChannelType = notificationChannelType;
    }
}
