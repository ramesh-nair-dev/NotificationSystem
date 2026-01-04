package org.example.controllers;

import org.example.dtos.NotifyUserRequestDTO;
import org.example.dtos.NotifyUserResponseDTO;
import org.example.services.NotificationService;
import org.example.utils.NotificationRequestValidator;

public class NotificationController {

    private NotificationService notificationService;
    private NotificationRequestValidator notificationRequestValidator;


    public NotificationController(
            NotificationService notificationService,
            NotificationRequestValidator notificationRequestValidator
    ) {
        this.notificationService = notificationService;
        this.notificationRequestValidator = notificationRequestValidator;
    }

    public NotifyUserResponseDTO notifyUser(
            NotifyUserRequestDTO notifyUserRequestDTO
    ) {
        notificationRequestValidator.validate(notifyUserRequestDTO);
        return notificationService.notifyUser(notifyUserRequestDTO);
    }
}
