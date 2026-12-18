package com.nishank.notification_service.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nishank.notification_service.event.BookingCreatedEvent;
import com.nishank.notification_service.service.NotificationProcessingService;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class BookingEventConsumer {

    private final ObjectMapper objectMapper;
    private final NotificationProcessingService processingService;

    public BookingEventConsumer(
            ObjectMapper objectMapper,
            NotificationProcessingService processingService) {

        this.objectMapper = objectMapper;
        this.processingService = processingService;
    }

    @KafkaListener(
        topics = "booking-created",
        groupId = "notification-group"
)
public void consume(
        String message,
        Acknowledgment acknowledgment) throws Exception {

    BookingCreatedEvent event =
            objectMapper.readValue(
                    message,
                    BookingCreatedEvent.class
            );

    processingService.process(event);

    acknowledgment.acknowledge();

    System.out.println(
            "Kafka offset acknowledged for event: "
                    + event.eventId()
    );
}
}