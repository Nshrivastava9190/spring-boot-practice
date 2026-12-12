package com.nishank.booking_service.dto;

public record BookingRequest(
        Long trainId,
        Long userId,
        Integer seatCount
) {
}
