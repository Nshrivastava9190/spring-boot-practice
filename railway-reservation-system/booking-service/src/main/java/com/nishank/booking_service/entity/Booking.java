package com.nishank.booking_service.entity;

import jakarta.persistence.*;
import com.nishank.booking_service.entity.BookingStatus;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(
            strategy =
            GenerationType.IDENTITY)
    private Long bookingId;

    private Long trainId;

    private Long userId;

    private Integer seatCount;

    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    public Booking() {
    }

    public Long getBookingId() {
    return bookingId;
}

public void setBookingId(Long bookingId) {
    this.bookingId = bookingId;
}

    public Long getTrainId() {
    return trainId;
}

public void setTrainId(Long trainId) {
    this.trainId = trainId;
}

public Long getUserId() {
    return userId;
}

public void setUserId(Long userId) {
    this.userId = userId;
}

public Integer getSeatCount() {
    return seatCount;
}

public void setSeatCount(Integer seatCount) {
    this.seatCount = seatCount;
}

public BookingStatus  getStatus() {
    return status;
}

public void setStatus(BookingStatus status) {
    this.status = status;
}
}