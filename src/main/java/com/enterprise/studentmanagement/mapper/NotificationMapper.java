package com.enterprise.studentmanagement.mapper;

import com.enterprise.studentmanagement.domain.entity.Notification;
import com.enterprise.studentmanagement.dto.notification.NotificationResponse;

public final class NotificationMapper {

    private NotificationMapper() {
    }

    public static NotificationResponse toResponse(Notification notification) {
        return new NotificationResponse(
                notification.getId(),
                notification.getTitle(),
                notification.getMessage(),
                notification.getType(),
                notification.isReadStatus(),
                notification.getRecipientUser() != null ? notification.getRecipientUser().getId() : null,
                notification.getRecipientUser() != null ? notification.getRecipientUser().getEmail() : null);
    }
}
