package org.example.utils;

import org.example.dtos.NotifyUserRequestDTO;
import org.example.exceptions.InvalidMessageContent;
import org.example.exceptions.InvalidNotificationChannelType;
import org.example.exceptions.InvalidUserIdException;
import org.example.models.NotificationChannelType;


public class NotificationRequestValidator{

    public boolean validate(NotifyUserRequestDTO request) {
        validateChannelType(request.getNotificationChannelTypeType());
        validateUserId(request.getUserID());
        validateMessage(request.getMessage());
        return true;

    }

    private void validateChannelType(NotificationChannelType notificationChannelType) {
        if (notificationChannelType == null) {
            throw new InvalidNotificationChannelType("Invalid Notification Type");
        }
    }

    private void validateUserId(long userId) {
        if (userId <= 0) {
            throw new InvalidUserIdException("Invalid User Id");
        }
    }

    private void validateMessage(String message) {
        if (message == null || message.trim().isEmpty()) {
            throw new InvalidMessageContent("Message content cannot be null or empty");
        }
    }


}
