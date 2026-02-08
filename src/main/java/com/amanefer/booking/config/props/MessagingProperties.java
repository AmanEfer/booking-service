package com.amanefer.booking.config.props;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Map;

@ConfigurationProperties(prefix = "messaging")
public record MessagingProperties(
        String broker,
        String topic,
        Jms jms,
        Kafka kafka
) {

    public record Jms(
            String brokerUrl,
            String user,
            String password,
            Map<String, Class<?>> typeMappings
    ) {
    }

    public record Kafka(
            String bootstrapServices,
            String groupId
    ) {
    }
}
