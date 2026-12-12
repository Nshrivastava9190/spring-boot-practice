package com.nishank.train_service.dto;

public record TrainRequest(
        String trainNumber,
        String trainName,
        String source,
        String destination,
        Integer totalSeats
) {
}