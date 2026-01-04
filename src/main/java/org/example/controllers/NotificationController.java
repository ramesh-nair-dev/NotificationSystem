package org.example.controllers;

import org.example.dtos.NotifyUserRequestDTO;
import org.example.dtos.NotifyUserResponseDTO;
import org.example.services.NotificationServices;
import org.example.utils.NotificationUtils;

public class NotificationController {

    private NotificationServices notificationServices;


    public NotificationController(
            NotificationServices notificationServices
    ) {
        this.notificationServices = notificationServices;
    }

    public NotifyUserResponseDTO notifyUser(
            NotifyUserRequestDTO notifyUserRequestDTO
    ) {
        NotificationUtils.checkValidNotificationChannelType(notifyUserRequestDTO.getNotificationType());
        NotificationUtils.checkValidUSerId(notifyUserRequestDTO.getUserID());
        NotificationUtils.checkValidMessage(notifyUserRequestDTO.getMessage());
        try{
            return notificationServices.notifyUser(notifyUserRequestDTO);
        }
        catch(Exception e){
            throw new RuntimeException("Failed to send notification: " + e.getMessage());
        }

    }
}
