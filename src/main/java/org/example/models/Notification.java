package org.example.models;

public class Notification extends BaseClass {
    private long userID;
    private String message;
    private NotificationChannelType type;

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

    public NotificationChannelType getType() {
        return type;
    }

    public void setType(NotificationChannelType type) {
        this.type = type;
    }
}
