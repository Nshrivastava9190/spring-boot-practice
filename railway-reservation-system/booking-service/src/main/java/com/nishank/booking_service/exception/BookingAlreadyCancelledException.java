package com.nishank.booking_service.exception;

public class BookingAlreadyCancelledException
        extends RuntimeException {

    public BookingAlreadyCancelledException(
            Long bookingId) {

        super(
            "Boking already cancelled: "
                    + bookingId);
    }
}