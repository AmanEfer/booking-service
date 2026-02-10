package com.amanefer.booking.messaging.artemis;

import com.amanefer.booking.dto.messaging.EnvelopeEvent;
import com.amanefer.booking.messaging.EventDispatcher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jms.annotation.JmsListener;

@Slf4j
@RequiredArgsConstructor
public class JmsEventConsumer {

    private final EventDispatcher eventDispatcher;

    @JmsListener(
            destination = "${messaging.topic}",
            containerFactory = "jmsListenerContainerFactory"
    )
    public void listen(EnvelopeEvent envelope) {
        log.info("Received event with: type={}", envelope.eventType());

        eventDispatcher.dispatch(envelope.payload());
    }
}
