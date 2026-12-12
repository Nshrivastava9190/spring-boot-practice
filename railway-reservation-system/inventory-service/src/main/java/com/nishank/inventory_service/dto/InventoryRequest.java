package com.nishank.inventory_service.dto;

public record InventoryRequest(
        Long trainId,
        Integer totalSeats,
        Integer availableSeats
) {
}