package com.example.notifications.infrastructure.api;

import com.example.notifications.application.GetNotificationsUseCase;
import com.example.notifications.application.SendNotificationUseCase;
import com.example.notifications.domain.model.Notification;
import com.example.notifications.domain.model.NotificationStatus;
import com.example.notifications.infrastructure.messaging.NotificationEvent;
import com.example.notifications.infrastructure.messaging.NotificationProducer;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    private final SendNotificationUseCase sendUseCase;
    private final GetNotificationsUseCase getUseCase;
    private final NotificationProducer producer;

    public NotificationController(SendNotificationUseCase sendUseCase,
                                   GetNotificationsUseCase getUseCase,
                                   NotificationProducer producer) {
        this.sendUseCase = sendUseCase;
        this.getUseCase = getUseCase;
        this.producer = producer;
    }

    @PostMapping
    public ResponseEntity<NotificationResponse> send(@Valid @RequestBody NotificationRequest request) {
        Notification notification = sendUseCase.execute(
            request.getRecipient(),
            request.getSubject(),
            request.getBody(),
            request.getType()
        );
        return ResponseEntity.ok(NotificationResponse.from(notification));
    }

    @PostMapping("/publish")
    public ResponseEntity<String> publish(@Valid @RequestBody NotificationRequest request) {
        producer.publish(new NotificationEvent(
            request.getRecipient(),
            request.getSubject(),
            request.getBody(),
            request.getType()
        ));
        return ResponseEntity.accepted().body("Event published to queue");
    }

    @GetMapping
    public ResponseEntity<List<NotificationResponse>> getAll(
            @RequestParam(required = false) NotificationStatus status) {
        List<Notification> notifications = status != null
            ? getUseCase.getByStatus(status)
            : getUseCase.getAll();
        return ResponseEntity.ok(notifications.stream().map(NotificationResponse::from).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<NotificationResponse> getById(@PathVariable UUID id) {
        return getUseCase.getById(id)
            .map(n -> ResponseEntity.ok(NotificationResponse.from(n)))
            .orElse(ResponseEntity.notFound().build());
    }
}
