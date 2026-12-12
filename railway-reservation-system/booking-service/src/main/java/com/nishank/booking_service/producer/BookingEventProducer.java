package com.nishank.booking_service.producer;

import com.nishank.booking_service.event.BookingCreatedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class BookingEventProducer {

    private static final String TOPIC = "booking-created";

    private final KafkaTemplate<String, BookingCreatedEvent> kafkaTemplate;

    public BookingEventProducer(
            KafkaTemplate<String, BookingCreatedEvent> kafkaTemplate) {

        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishBookingCreated(BookingCreatedEvent event) {

        kafkaTemplate.send(
                TOPIC,
                event.bookingId().toString(),
                event
        );
    }
}