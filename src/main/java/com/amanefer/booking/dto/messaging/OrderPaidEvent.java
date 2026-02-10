package com.amanefer.booking.dto.messaging;

import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

@Builder
public record OrderPaidEvent(
        UUID orderId,
        UUID userId,
        UUID eventId,
        Long seatId,
        Instant paidAt
) implements EventMessage {
}
