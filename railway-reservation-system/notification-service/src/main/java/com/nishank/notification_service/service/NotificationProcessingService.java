package com.nishank.notification_service.service;

import com.nishank.notification_service.entity.Notification;
import com.nishank.notification_service.entity.ProcessedEvent;
import com.nishank.notification_service.event.BookingCreatedEvent;
import com.nishank.notification_service.repository.NotificationRepository;
import com.nishank.notification_service.repository.ProcessedEventRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NotificationProcessingService {

    private final NotificationRepository notificationRepository;
    private final ProcessedEventRepository processedEventRepository;

    public NotificationProcessingService(
            NotificationRepository notificationRepository,
            ProcessedEventRepository processedEventRepository) {

        this.notificationRepository = notificationRepository;
        this.processedEventRepository = processedEventRepository;
    }

    @Transactional
    public void process(BookingCreatedEvent event) {

        if (processedEventRepository.existsById(event.eventId())) {
            System.out.println("Duplicate event skipped: " + event.eventId());
            return;
        }

        Notification notification = new Notification(
                event.eventId(),
                event.bookingId()
        );

        notificationRepository.save(notification);

        processedEventRepository.save(
                new ProcessedEvent(event.eventId())
        );

        System.out.println("Notification created for booking: "
                + event.bookingId());
    }
}