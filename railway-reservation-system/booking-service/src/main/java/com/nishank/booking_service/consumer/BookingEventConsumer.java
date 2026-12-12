package com.nishank.booking_service.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class BookingEventConsumer {

//     @KafkaListener(
//             topics = "booking-created",
//             groupId = "booking-group")
//     public void consume(
//             String message) {

//         System.out.println(
//                 "Kafka Event Received -> "
//                         + message);
//     }
}