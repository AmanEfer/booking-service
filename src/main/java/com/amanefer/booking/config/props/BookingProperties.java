package com.amanefer.booking.config.props;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@ConfigurationProperties(prefix = "app.seats")
public record BookingProperties(
        Duration holdTtl
) {
}
