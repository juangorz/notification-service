package com.example.notifications.domain.port;

import com.example.notifications.domain.model.Notification;

public interface NotificationSender {
    void send(Notification notification);
}
