package com.nishank.inventory_service.dto;

public record SeatReleaseRequest(
        Long trainId,
        Integer seatCount
) {
}