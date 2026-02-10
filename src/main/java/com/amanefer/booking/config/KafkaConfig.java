package com.amanefer.booking.config;

import com.amanefer.booking.dto.messaging.EnvelopeEvent;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;

@Configuration
@EnableKafka
@ConditionalOnProperty(
        prefix = "messaging",
        name = "broker",
        havingValue = "kafka"
)
public class KafkaConfig {

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, EnvelopeEvent> kafkaListenerContainerFactory(
            ConsumerFactory<String, EnvelopeEvent> consumerFactory
    ) {
        var factory = new ConcurrentKafkaListenerContainerFactory<String, EnvelopeEvent>();
        factory.setConsumerFactory(consumerFactory);

        return factory;
    }
}
