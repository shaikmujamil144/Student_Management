package com.enterprise.studentmanagement.service.impl;

import com.enterprise.studentmanagement.domain.entity.Notification;
import com.enterprise.studentmanagement.domain.entity.User;
import com.enterprise.studentmanagement.dto.notification.NotificationRequest;
import com.enterprise.studentmanagement.dto.notification.NotificationResponse;
import com.enterprise.studentmanagement.exception.ResourceNotFoundException;
import com.enterprise.studentmanagement.mapper.NotificationMapper;
import com.enterprise.studentmanagement.repository.NotificationRepository;
import com.enterprise.studentmanagement.repository.UserRepository;
import com.enterprise.studentmanagement.service.NotificationService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
@SuppressWarnings("null")
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    @Override
    public NotificationResponse create(NotificationRequest request) {
        User user = request.recipientUserId() == null ? null : userRepository.findById(request.recipientUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + request.recipientUserId()));
        Notification notification = Notification.builder()
                .title(request.title())
                .message(request.message())
                .type(request.type())
                .recipientUser(user)
                .build();
        return NotificationMapper.toResponse(notificationRepository.save(notification));
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getForUser(Long userId) {
        return notificationRepository.findByRecipientUser_IdOrderByCreatedAtDesc(userId).stream().map(NotificationMapper::toResponse).toList();
    }
}
