package com.nishank.booking_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(
            BookingNotFoundException.class)
    @ResponseStatus(
           HttpStatus.NOT_FOUND)
   public Map<String, Object>
    handleBookingNotFound(
            BookingNotFoundException ex) {

       return Map.of(
                "timestamp",
                LocalDateTime.now(),
                "message",
                ex.getMessage());
    }

    @ExceptionHandler(
        BookingAlreadyCancelledException.class)
    @ResponseStatus(
        HttpStatus.BAD_REQUEST)
public Map<String, Object>
handleAlreadyCancelled(
        BookingAlreadyCancelledException ex) {

    return Map.of(
            "timestamp",
            LocalDateTime.now(),
            "message",
            ex.getMessage());
}
}