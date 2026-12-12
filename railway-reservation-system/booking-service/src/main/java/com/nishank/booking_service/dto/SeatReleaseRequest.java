package com.nishank.booking_service.dto;

public record SeatReleaseRequest(
        Long trainId,
        Integer seatCount
) {
}