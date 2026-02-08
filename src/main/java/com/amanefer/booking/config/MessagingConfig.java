package com.amanefer.booking.config;

import com.amanefer.booking.messaging.EventDispatcher;
import com.amanefer.booking.messaging.artemis.JmsEventConsumer;
import com.amanefer.booking.messaging.kafka.KafkaEventConsumer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class MessagingConfig {

    private final EventDispatcher dispatcher;

    @Bean
    @ConditionalOnProperty(
            prefix = "messaging",
            name = "broker",
            havingValue = "artemis"
    )
    public JmsEventConsumer jmsEventConsumer() {
        log.info("Created jmsEventConsumer bean. Using Artemis");

        return new JmsEventConsumer(dispatcher);
    }

    @Bean
    @ConditionalOnProperty(
            prefix = "messaging",
            name = "broker",
            havingValue = "kafka"
    )
    public KafkaEventConsumer kafkaEventConsumer() {
        log.info("Created kafkaEventConsumer bean. Using Kafka");

        return new KafkaEventConsumer(dispatcher);
    }
}
