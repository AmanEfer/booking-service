package com.amanefer.booking.dto.jms;

public sealed interface EventMessage permits OrderPaidEvent {
}
