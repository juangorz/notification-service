# Notification Service

Microservice for managing and dispatching notifications via REST API and asynchronous messaging. Built with hexagonal architecture to ensure clean separation between business logic and infrastructure.

## Architecture

The project follows hexagonal architecture (ports & adapters):

- **Domain**: Core business entities and port interfaces. No framework dependencies.
- **Application**: Use cases orchestrating domain logic.
- **Infrastructure**: Adapters connecting the domain to external systems (PostgreSQL, RabbitMQ, HTTP).

```
src/main/java/com/example/notifications/
├── domain/
│   ├── model/          # Notification, NotificationStatus, NotificationType
│   └── port/           # NotificationRepository, NotificationSender (interfaces)
├── application/        # SendNotificationUseCase, GetNotificationsUseCase
└── infrastructure/
    ├── api/            # REST controllers and DTOs
    ├── messaging/      # RabbitMQ consumer and producer
    ├── persistence/    # JPA adapter and entity
    └── config/         # RabbitMQ configuration
```

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.3 |
| Messaging | RabbitMQ (Spring AMQP) |
| Database | PostgreSQL (Spring Data JPA) |
| Observability | Prometheus (Micrometer) + Spring Actuator |
| Containerization | Docker + Docker Compose |
| CI/CD | GitHub Actions |
| Build | Maven |

## API Endpoints

### Send a notification (synchronous)

```http
POST /api/v1/notifications
Content-Type: application/json

{
  "recipient": "user@example.com",
  "subject": "Hello",
  "body": "This is a notification",
  "type": "EMAIL"
}
```

### Publish a notification event (asynchronous via RabbitMQ)

```http
POST /api/v1/notifications/publish
Content-Type: application/json

{
  "recipient": "user@example.com",
  "subject": "Hello",
  "body": "This is a notification",
  "type": "PUSH"
}
```

### Get all notifications

```http
GET /api/v1/notifications
GET /api/v1/notifications?status=PENDING
GET /api/v1/notifications/{id}
```

## Two messaging flows

**Synchronous flow** — `POST /api/v1/notifications`:
The notification is created, persisted as `PENDING`, processed immediately and marked as `PROCESSED` or `FAILED`. The response is returned once processing is complete.

**Asynchronous flow** — `POST /api/v1/notifications/publish`:
The event is published to RabbitMQ and the API returns `202 Accepted` immediately. The consumer picks it up from the queue and processes it in the background.

## Running locally

Requirements: Java 17, Docker

```bash
# Start PostgreSQL and RabbitMQ
docker-compose up -d postgres rabbitmq

# Run the application
mvn spring-boot:run
```

The service will be available at `http://localhost:8080`.

RabbitMQ management UI: `http://localhost:15672` (guest/guest)

## Observability

Spring Actuator exposes metrics in Prometheus format:

```bash
curl http://localhost:8080/actuator/prometheus
curl http://localhost:8080/actuator/health
```

Metrics include HTTP request counts, response times, JVM stats and RabbitMQ connection health.

## CI/CD

GitHub Actions pipeline runs on every push to `main`:
- Builds the project with Maven
- Runs tests against real PostgreSQL and RabbitMQ services
- Builds the Docker image
