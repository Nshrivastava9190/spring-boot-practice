package com.nishank.booking_service.dto;
import com.nishank.booking_service.entity.BookingStatus;


public record BookingResponse(
        Long bookingId,
        Long trainId,
        Long userId,
        Integer seatCount,
        BookingStatus status
) {
}