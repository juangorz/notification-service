package com.example.notifications.application;

import com.example.notifications.domain.model.Notification;
import com.example.notifications.domain.model.NotificationStatus;
import com.example.notifications.domain.port.NotificationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class GetNotificationsUseCase {

    private final NotificationRepository repository;

    public GetNotificationsUseCase(NotificationRepository repository) {
        this.repository = repository;
    }

    public List<Notification> getAll() {
        return repository.findAll();
    }

    public Optional<Notification> getById(UUID id) {
        return repository.findById(id);
    }

    public List<Notification> getByStatus(NotificationStatus status) {
        return repository.findByStatus(status);
    }
}
