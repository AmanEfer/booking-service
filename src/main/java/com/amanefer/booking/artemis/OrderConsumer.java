package com.amanefer.booking.artemis;

import com.amanefer.booking.dto.OrderPaidEvent;
import com.amanefer.booking.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderConsumer {

    private final BookingService bookingService;

    @JmsListener(
            destination = "${app.jms.order-paid-topic}",
            containerFactory = "jmsListenerContainerFactory"
    )
    public void listen(OrderPaidEvent event) {
        bookingService.releaseSeat(event.eventId(), event.seatId());
    }
}
