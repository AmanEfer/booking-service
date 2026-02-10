package com.amanefer.booking.messaging.handler.impl;

import com.amanefer.booking.dto.messaging.OrderPaidEvent;
import com.amanefer.booking.messaging.handler.EventHandler;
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
