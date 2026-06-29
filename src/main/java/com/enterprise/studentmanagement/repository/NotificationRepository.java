package com.enterprise.studentmanagement.repository;

import com.enterprise.studentmanagement.domain.entity.Notification;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByRecipientUser_IdOrderByCreatedAtDesc(Long userId);
}
