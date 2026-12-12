package com.nishank.inventory_service.dto;

public record SeatReservationRequest(
        Long trainId,
        Integer seatCount
) {
}