package com.enterprise.studentmanagement.dto.notification;

import com.enterprise.studentmanagement.domain.enums.NotificationType;

public record NotificationResponse(
        Long id,
        String title,
        String message,
        NotificationType type,
        boolean readStatus,
        Long recipientUserId,
        String recipientEmail) {
}
