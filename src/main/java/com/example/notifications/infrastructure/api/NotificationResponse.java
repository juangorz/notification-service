package com.example.notifications.infrastructure.api;

import com.example.notifications.domain.model.Notification;
import com.example.notifications.domain.model.NotificationStatus;
import com.example.notifications.domain.model.NotificationType;

import java.time.LocalDateTime;
import java.util.UUID;

public class NotificationResponse {

    private UUID id;
    private String recipient;
    private String subject;
    private NotificationStatus status;
    private NotificationType type;
    private LocalDateTime createdAt;
    private LocalDateTime processedAt;

    public static NotificationResponse from(Notification n) {
        NotificationResponse r = new NotificationResponse();
        r.id = n.getId();
        r.recipient = n.getRecipient();
        r.subject = n.getSubject();
        r.status = n.getStatus();
        r.type = n.getType();
        r.createdAt = n.getCreatedAt();
        r.processedAt = n.getProcessedAt();
        return r;
    }

    public UUID getId() { return id; }
    public String getRecipient() { return recipient; }
    public String getSubject() { return subject; }
    public NotificationStatus getStatus() { return status; }
    public NotificationType getType() { return type; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getProcessedAt() { return processedAt; }
}
