package com.enterprise.studentmanagement.dto.notification;

import com.enterprise.studentmanagement.domain.enums.NotificationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record NotificationRequest(
        @NotBlank @Size(max = 180) String title,
        @NotBlank @Size(max = 1000) String message,
        @NotNull NotificationType type,
        Long recipientUserId) {
}
