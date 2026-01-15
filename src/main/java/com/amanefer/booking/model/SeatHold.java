package com.amanefer.booking.model;

import java.time.Instant;
import java.util.UUID;

public record SeatHold(
        UUID userId,
        Instant holdAt
) {
}
