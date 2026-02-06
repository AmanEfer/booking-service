package com.amanefer.booking.artemis;

import com.amanefer.booking.dto.jms.EnvelopeEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderConsumer {

    private final EventDispatcher eventDispatcher;

    @JmsListener(
            destination = "${app.jms.order-paid-topic}",
            containerFactory = "jmsListenerContainerFactory"
    )
    public void listen(EnvelopeEvent envelope) {
        log.info("Received event with: type={}", envelope.eventType());

        eventDispatcher.dispatch(envelope.payload());
    }
}
