package org.example.services;

import org.example.dtos.NotifyUserRequestDTO;
import org.example.dtos.NotifyUserResponseDTO;
import org.example.factory.NotificationChannelFactory;
import org.example.interfaces.NotificationChannel;
import org.example.retries.RetryExecutor;

public class NotificationService {

    private RetryExecutor retryExecutor;

    public NotificationService(RetryExecutor retryExecutor) {
        this.retryExecutor = retryExecutor;
    }

    public NotifyUserResponseDTO notifyUser(
            NotifyUserRequestDTO notifyUserRequestDTO
    ) {
        // Implementation for notifying user
        NotificationChannel channel = NotificationChannelFactory.getNotificationChannel(notifyUserRequestDTO.getNotificationChannelTypeType());
            channel.sendNotification(notifyUserRequestDTO.getUserID(), notifyUserRequestDTO.getMessage());
            boolean responseFromRetryExecutor = retryExecutor.execute(()-> channel.sendNotification(notifyUserRequestDTO.getUserID(), notifyUserRequestDTO.getMessage()));

            if(responseFromRetryExecutor){
                return NotifyUserResponseDTO.success(notifyUserRequestDTO.getUserID(), notifyUserRequestDTO.getNotificationChannelTypeType());
            }

            return NotifyUserResponseDTO.failure(notifyUserRequestDTO.getUserID(),notifyUserRequestDTO.getNotificationChannelTypeType(), "Failed to send notification after retries");

    }
}
