# Railway Reservation System - Project Progress

## 1. Project Overview

Learning project inspired by IRCTC railway reservations.

### Technology Stack
- Java 21
- Spring Boot
- Spring Data JPA / Hibernate
- PostgreSQL
- Apache Kafka
- OpenFeign
- Docker Compose
- GitHub Codespaces

## 2. Project Structure

### Train Service
- Port: 8081
- Train REST APIs
- PostgreSQL persistence
- Status: Implemented

### Inventory Service
- Port: 8082
- Seat availability
- Seat reservation and release
- Optimistic locking
- Status: Implemented

### Booking Service
- Port: 8083
- Booking creation
- Booking cancellation
- OpenFeign integration
- Compensating transaction logic
- Kafka event publishing
- Status: Implemented

### Notification Service
- Port: 8084
- Kafka consumer
- PostgreSQL persistence
- Sequential duplicate-event detection
- Manual Kafka acknowledgment
- Status: In progress

## 3. Kafka Configuration

Topic: booking-created

Consumer Group: notification-group

Kafka Container: railway-kafka

PostgreSQL Container: railway-postgres

Notification Database: notificationdb

### Notification Tables
- notifications
- processed_events

### Kafka Consumer Configuration

spring.kafka.listener.ack-mode=manual_immediate

spring.kafka.consumer.enable-auto-commit=false

## 4. Completed Milestones

- [x] Train Service implementation
- [x] Inventory Service implementation
- [x] Booking Service implementation
- [x] PostgreSQL integration
- [x] Kafka producer integration
- [x] Notification Service consumer
- [x] JSON deserialization
- [x] Transactional notification processing
- [x] Sequential consumer idempotency
- [x] Manual Kafka acknowledgment
- [x] Consumer offset verification

## 5. Latest Verified Test

Kafka consumer group: notification-group

Topic: booking-created

Partition: 0

Current offset: 12

Log end offset: 12

Consumer lag: 0

Duplicate-event test:
- Same event ID delivered twice.
- First event created a notification.
- Second event was skipped.
- PostgreSQL contained one notification record.

## 6. Current Development Status

Current milestone:

Kafka retry and Dead Letter Topic implementation.

Not yet implemented:
- DefaultErrorHandler configuration
- FixedBackOff retry policy
- DeadLetterPublishingRecoverer
- Dead Letter Topic
- Concurrent duplicate-event protection

## 7. Next Development Steps

1. Implement KafkaErrorHandlerConfig.java
2. Configure DefaultErrorHandler
3. Configure FixedBackOff
4. Configure DeadLetterPublishingRecoverer
5. Test PostgreSQL failure scenarios
6. Test invalid Kafka messages
7. Verify DLT records and consumer offsets
8. Improve concurrent idempotency
9. Implement Transactional Outbox
10. Implement Payment Service and Saga

## 8. Future Roadmap

### Backend
- Payment Service
- Saga orchestration
- Transactional Outbox
- Spring Security
- API Gateway
- Resilience4J
- Flyway
- Integration testing

### Angular Frontend
- Angular standalone components
- NgRx Store, Effects, Selectors
- NgRx SignalStore
- Angular Signals
- RxJS
- Reactive forms
- Angular Material
- Train route maps
- Authentication
- Admin dashboard
- Performance optimization
- Playwright testing

### AI Integration
- Python
- FastAPI
- LLM integration
- RAG
- Vector databases
- AI railway support assistant

### Cloud and DevOps
- Docker
- Kubernetes
- AWS
- CI/CD
- Monitoring

## 9. Development Principles

- Follow Single Responsibility Principle.
- Understand concepts before implementation.
- Develop one feature at a time.
- Test each feature before proceeding.
- Discuss production failure scenarios.
- Maintain clean architecture.
- Explain important code changes and commands.

## 10. Next Session

Resume with Kafka retry and Dead Letter Topic configuration.

Before development:
1. Start PostgreSQL and Kafka.
2. Start all four microservices.
3. Verify applications are running.
4. Continue from the current milestone.