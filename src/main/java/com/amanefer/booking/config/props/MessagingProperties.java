package com.amanefer.booking.config.props;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Map;

@ConfigurationProperties(prefix = "messaging")
public record MessagingProperties(
        String broker,
        String topic,
        Map<String, Class<?>> typeMappings
) {
}