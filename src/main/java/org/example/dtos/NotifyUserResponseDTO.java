package org.example.dtos;

import org.example.models.NotificationChannelType;

public class NotifyUserResponseDTO {

    public String getResponseMessage() {
        return responseMessage;
    }

    public void setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
    }

    public ResponseStatus getResponseStatus() {
        return responseStatus;
    }

    public void setResponseStatus(ResponseStatus responseStatus) {
        this.responseStatus = responseStatus;
    }

    private String responseMessage;
    private ResponseStatus responseStatus;

    public static NotifyUserResponseDTO failure(long userId , NotificationChannelType notificationChannelType, String reason) {
        NotifyUserResponseDTO notifyUserResponseDTO = new NotifyUserResponseDTO();
        notifyUserResponseDTO.setResponseMessage("Notification failed: " + reason);
        notifyUserResponseDTO.setResponseStatus(ResponseStatus.FAILURE);
        return notifyUserResponseDTO;
    }
    public static NotifyUserResponseDTO success(long userId , NotificationChannelType notificationChannelType) {
        NotifyUserResponseDTO notifyUserResponseDTO = new NotifyUserResponseDTO();
        notifyUserResponseDTO.setResponseMessage("Notification succeeded: ");
        notifyUserResponseDTO.setResponseStatus(ResponseStatus.SUCCESS);
        return notifyUserResponseDTO;
    }




}
