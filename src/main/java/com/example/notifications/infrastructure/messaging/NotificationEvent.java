package com.example.notifications.infrastructure.messaging;

import com.example.notifications.domain.model.NotificationType;
import java.io.Serializable;

public class NotificationEvent implements Serializable {

    private String recipient;
    private String subject;
    private String body;
    private NotificationType type;

    public NotificationEvent() {}

    public NotificationEvent(String recipient, String subject, String body, NotificationType type) {
        this.recipient = recipient;
        this.subject = subject;
        this.body = body;
        this.type = type;
    }

    public String getRecipient() { return recipient; }
    public void setRecipient(String recipient) { this.recipient = recipient; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }
    public NotificationType getType() { return type; }
    public void setType(NotificationType type) { this.type = type; }
}
