package com.enterprise.studentmanagement.service;

import com.enterprise.studentmanagement.dto.notification.NotificationRequest;
import com.enterprise.studentmanagement.dto.notification.NotificationResponse;
import java.util.List;

public interface NotificationService {
    NotificationResponse create(NotificationRequest request);
    List<NotificationResponse> getForUser(Long userId);
}
