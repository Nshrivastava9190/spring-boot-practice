package com.nishank.booking_service.service;

import com.nishank.booking_service.entity.*;
import com.nishank.booking_service.dto.BookingRequest;
import com.nishank.booking_service.dto.*;
import com.nishank.booking_service.repository.BookingRepository;
import com.nishank.booking_service.client.InventoryClient;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import java.util.*;
import com.nishank.booking_service.exception.*;
import com.nishank.booking_service.producer.*;
import com.nishank.booking_service.event.BookingCreatedEvent;


@Service
@Transactional
public class BookingService {

    private final BookingRepository repository;
    private final InventoryClient inventoryClient;
    private final BookingEventProducer producer;

    public BookingService(
            BookingRepository repository,
            InventoryClient inventoryClient,
            BookingEventProducer producer) {

        this.repository = repository;
        this.inventoryClient = inventoryClient;
        this.producer = producer;
    }

@Transactional
public BookingResponse createBooking(
        BookingRequest request) {

    try {

        inventoryClient.reserveSeats(
                new SeatReservationRequest(
                        request.trainId(),
                        request.seatCount()));

        Booking booking = new Booking();

        booking.setTrainId(
                request.trainId());

        booking.setUserId(
                request.userId());

        booking.setSeatCount(
                request.seatCount());

        booking.setStatus(
                BookingStatus.CONFIRMED);

        Booking savedBooking = repository.save(
                booking);
        
        producer.publishBookingCreated(
        new BookingCreatedEvent(
                UUID.randomUUID(),
                savedBooking.getBookingId(),
                savedBooking.getTrainId(),
                savedBooking.getUserId(),
                savedBooking.getSeatCount(),
                savedBooking.getStatus().name()
        )
);
        // producer.publishBookingCreated(
        // new BookingCreatedEvent(
        //         savedBooking.getBookingId(),
        //         savedBooking.getTrainId(),
        //         savedBooking.getUserId(),
        //         savedBooking.getSeatCount(),
        //         savedBooking.getStatus().name()
        // ));

        return mapToResponse(
        savedBooking);

    } catch (Exception ex) {

        inventoryClient.releaseSeats(
                new SeatReleaseRequest(
                        request.trainId(),
                        request.seatCount()));

        throw ex;
    }
}

public List<BookingResponse> getAllBookings() {

    return repository.findAll().stream()
        .map(this::mapToResponse)
        .toList();
}

public BookingResponse getBooking(
        Long bookingId) {

    Booking booking =  repository.findById(
            bookingId)
            .orElseThrow(()-> new BookingNotFoundException(bookingId));

            return mapToResponse(booking);

}

@Transactional
public BookingResponse cancelBooking(
        Long bookingId) {

    Booking booking =
            repository.findById(
                    bookingId)
                    .orElseThrow(
                            () ->
                                    new BookingNotFoundException(
                                            bookingId));

    if (booking.getStatus()
            == BookingStatus.CANCELLED) {

        throw new BookingAlreadyCancelledException(
                bookingId);
    }

    inventoryClient.releaseSeats(
            new SeatReleaseRequest(
                    booking.getTrainId(),
                    booking.getSeatCount()));

    booking.setStatus(
            BookingStatus.CANCELLED);

    return mapToResponse(
            repository.save(
                    booking));
}

private BookingResponse mapToResponse(
        Booking booking) {

    return new BookingResponse(
            booking.getBookingId(),
            booking.getTrainId(),
            booking.getUserId(),
            booking.getSeatCount(),
            booking.getStatus()
    );
}

}