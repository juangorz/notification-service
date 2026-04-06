package com.example.notifications.application;

import com.example.notifications.domain.model.Notification;
import com.example.notifications.domain.model.NotificationType;
import com.example.notifications.domain.port.NotificationRepository;
import com.example.notifications.domain.port.NotificationSender;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class SendNotificationUseCase {

    private static final Logger log = LoggerFactory.getLogger(SendNotificationUseCase.class);

    private final NotificationRepository repository;
    private final NotificationSender sender;

    public SendNotificationUseCase(NotificationRepository repository, NotificationSender sender) {
        this.repository = repository;
        this.sender = sender;
    }

    public Notification execute(String recipient, String subject, String body, NotificationType type) {
        log.debug("Creating notification for recipient: {}", recipient);

        Notification notification = new Notification(recipient, subject, body, type);
        repository.save(notification);

        try {
            sender.send(notification);
            notification.markAsProcessed();
            log.info("Notification {} processed successfully", notification.getId());
        } catch (Exception e) {
            notification.markAsFailed();
            log.error("Failed to process notification {}: {}", notification.getId(), e.getMessage());
        }

        return repository.save(notification);
    }
}
