package com.example.notifications.infrastructure.persistence;

import com.example.notifications.domain.model.Notification;
import com.example.notifications.domain.model.NotificationStatus;
import com.example.notifications.domain.port.NotificationRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class NotificationRepositoryAdapter implements NotificationRepository {

    private final JpaNotificationRepository jpaRepository;

    public NotificationRepositoryAdapter(JpaNotificationRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Notification save(Notification notification) {
        NotificationEntity entity = toEntity(notification);
        NotificationEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<Notification> findById(UUID id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<Notification> findAll() {
        return jpaRepository.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public List<Notification> findByStatus(NotificationStatus status) {
        return jpaRepository.findByStatus(status).stream().map(this::toDomain).toList();
    }

    private NotificationEntity toEntity(Notification n) {
        NotificationEntity e = new NotificationEntity();
        e.setId(n.getId());
        e.setRecipient(n.getRecipient());
        e.setSubject(n.getSubject());
        e.setBody(n.getBody());
        e.setStatus(n.getStatus());
        e.setType(n.getType());
        e.setCreatedAt(n.getCreatedAt());
        e.setProcessedAt(n.getProcessedAt());
        return e;
    }

    private Notification toDomain(NotificationEntity e) {
        Notification n = new Notification(e.getRecipient(), e.getSubject(), e.getBody(), e.getType());
        n.setId(e.getId());
        n.setStatus(e.getStatus());
        n.setProcessedAt(e.getProcessedAt());
        return n;
    }
}
