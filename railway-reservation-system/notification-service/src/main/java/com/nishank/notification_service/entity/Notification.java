package com.nishank.notification_service.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "event_id", nullable = false, unique = true)
    private UUID eventId;

    @Column(name = "booking_id", nullable = false)
    private Long bookingId;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private NotificationStatus status;

    protected Notification() {
    }

    public Notification(UUID eventId, Long bookingId) {
        this.eventId = eventId;
        this.bookingId = bookingId;
        this.status = NotificationStatus.PENDING;
    }

    public Long getId() {
        return id;
    }

    public UUID getEventId() {
        return eventId;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public NotificationStatus getStatus() {
        return status;
    }
}