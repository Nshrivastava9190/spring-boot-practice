package com.nishank.booking_service.event;
import java.util.UUID;

public record BookingCreatedEvent(
        UUID eventId,
        Long bookingId,
        Long trainId,
        Long userId,
        Integer seatCount,
        String status
) {
}