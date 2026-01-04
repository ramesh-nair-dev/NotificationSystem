package org.example.services;

import org.example.dtos.NotifyUserRequestDTO;
import org.example.dtos.NotifyUserResponseDTO;
import org.example.factory.NotificationChannelFactory;
import org.example.interfaces.NotificationChannel;
import org.example.models.NotificationType;

public class NotificationServices {

    public NotifyUserResponseDTO notifyUser(
            NotifyUserRequestDTO notifyUserRequestDTO
    ) {
        // Implementation for notifying user
        NotificationChannel channel = NotificationChannelFactory.getNotificationChannel(notifyUserRequestDTO.getNotificationType());
        try{
            channel.sendNotification(notifyUserRequestDTO.getUserID(), notifyUserRequestDTO.getMessage());
            return NotifyUserResponseDTO.from(notifyUserRequestDTO.getUserID(), notifyUserRequestDTO.getNotificationType());
        }
        catch (Exception e){
            throw new RuntimeException("Failed to send notification: " + e.getMessage());
        }
    }
}
