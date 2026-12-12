package com.nishank.booking_service.dto;

public record InventoryResponse(
        Long trainId,
        Integer totalSeats,
        Integer availableSeats,
        Long version
) {
}