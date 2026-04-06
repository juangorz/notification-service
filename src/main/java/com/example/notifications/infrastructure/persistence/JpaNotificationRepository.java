package com.example.notifications.infrastructure.persistence;

import com.example.notifications.domain.model.NotificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface JpaNotificationRepository extends JpaRepository<NotificationEntity, UUID> {
    List<NotificationEntity> findByStatus(NotificationStatus status);
}
