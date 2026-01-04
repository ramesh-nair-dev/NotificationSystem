package org.example.dtos;

import org.example.models.NotificationType;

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

    public static NotifyUserResponseDTO from (long userId , NotificationType notificationType) {
        NotifyUserResponseDTO notifyUserResponseDTO = new NotifyUserResponseDTO();
        notifyUserResponseDTO.setResponseMessage("Notification sent to user " + userId + " via " + notificationType);
        notifyUserResponseDTO.setResponseStatus(ResponseStatus.SUCCESS);
        return notifyUserResponseDTO;
    }




}
