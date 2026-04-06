package com.example.notifications.infrastructure.messaging;

import com.example.notifications.domain.model.Notification;
import com.example.notifications.domain.port.NotificationSender;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class NotificationSenderAdapter implements NotificationSender {

    private static final Logger log = LoggerFactory.getLogger(NotificationSenderAdapter.class);

    @Override
    public void send(Notification notification) {
        log.info("Sending {} notification to {}: {}",
            notification.getType(),
            notification.getRecipient(),
            notification.getSubject());
    }
}
