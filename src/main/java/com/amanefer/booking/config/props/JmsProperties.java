package com.amanefer.booking.config.props;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Map;

@ConfigurationProperties(prefix = "app.jms")
public record JmsProperties(
        Map<String, Class<?>> typeMappings
) {
}
