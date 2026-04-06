package com.example.notifications.domain.port;

import com.example.notifications.domain.model.Notification;
import com.example.notifications.domain.model.NotificationStatus;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface NotificationRepository {
    Notification save(Notification notification);
    Optional<Notification> findById(UUID id);
    List<Notification> findAll();
    List<Notification> findByStatus(NotificationStatus status);
}
