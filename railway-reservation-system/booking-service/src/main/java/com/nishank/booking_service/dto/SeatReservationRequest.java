package com.nishank.booking_service.dto;

public record SeatReservationRequest(
        Long trainId,
        Integer seatCount
) {
}