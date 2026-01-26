package com.amanefer.booking.dto;

import lombok.Builder;

import java.util.UUID;

@Builder
public record SeatSelectionRequest(
        UUID userId,
        UUID eventId,
        Long seatId
) {
}
