package com.nishank.booking_service.controller;

import com.nishank.booking_service.service.BookingService;
import com.nishank.booking_service.entity.*;
import com.nishank.booking_service.dto.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/booking")
public class BookingController {

    private final BookingService service;

    public BookingController(
            BookingService service) {

        this.service = service;
    }

    @PostMapping
    public BookingResponse create(
            @RequestBody
            BookingRequest request) {

        return service.createBooking(
                request);
    }

    @GetMapping
public List<BookingResponse> getAllBookings() {

    return service.getAllBookings();
}

@GetMapping("/{bookingId}")
public BookingResponse getBooking(
        @PathVariable Long bookingId) {

    return service.getBooking(
            bookingId);
}

@PostMapping("/{bookingId}/cancel")
public BookingResponse cancelBooking(
        @PathVariable Long bookingId) {

    return service.cancelBooking(
            bookingId);
}
}