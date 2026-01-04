package org.example.exceptions;

public class InvalidNotificationChannelType extends RuntimeException {
    public InvalidNotificationChannelType(String message) {
        super(message);
    }
}
