package com.amanefer.booking.artemis.handler.impl;

import com.amanefer.booking.artemis.handler.EventHandler;
import com.amanefer.booking.dto.jms.OrderPaidEvent;
import com.amanefer.booking.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderPaidHandler implements EventHandler<OrderPaidEvent> {

    private final BookingService bookingService;

    @Override
    public Class<OrderPaidEvent> getSupportedType() {
        return OrderPaidEvent.class;
    }

    @Override
    public void handle(OrderPaidEvent event) {
        bookingService.releaseSeat(event.eventId(), event.seatId());
    }
}
