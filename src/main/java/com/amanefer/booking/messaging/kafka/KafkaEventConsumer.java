package com.amanefer.booking.messaging.kafka;

import com.amanefer.booking.dto.messaging.EnvelopeEvent;
import com.amanefer.booking.messaging.EventDispatcher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;

@Slf4j
@RequiredArgsConstructor
public class KafkaEventConsumer {

    private final EventDispatcher dispatcher;

    @KafkaListener(
            topics = "${messaging.topic}",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void listen(EnvelopeEvent envelope) {
        log.info("Received event with: type={}", envelope.eventType());

        dispatcher.dispatch(envelope.payload());
    }
}
