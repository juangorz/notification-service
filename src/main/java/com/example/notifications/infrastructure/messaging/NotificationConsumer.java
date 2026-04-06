package com.example.notifications.infrastructure.messaging;

import com.example.notifications.application.SendNotificationUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationConsumer {

    private static final Logger log = LoggerFactory.getLogger(NotificationConsumer.class);

    private final SendNotificationUseCase sendNotificationUseCase;

    public NotificationConsumer(SendNotificationUseCase sendNotificationUseCase) {
        this.sendNotificationUseCase = sendNotificationUseCase;
    }

    @RabbitListener(queues = "${rabbitmq.queue.notifications}")
    public void consume(NotificationEvent event) {
        log.info("Received notification event for recipient: {}", event.getRecipient());
        sendNotificationUseCase.execute(
            event.getRecipient(),
            event.getSubject(),
            event.getBody(),
            event.getType()
        );
    }
}
