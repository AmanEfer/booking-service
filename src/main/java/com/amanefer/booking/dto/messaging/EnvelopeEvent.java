package com.amanefer.booking.dto.messaging;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Builder;

import java.time.Instant;

@Builder
public record EnvelopeEvent(

        Instant createdAt,
        EventType eventType,

        @JsonTypeInfo(
                use = JsonTypeInfo.Id.NAME,
                include = JsonTypeInfo.As.EXTERNAL_PROPERTY,
                property = "eventType"
        )
        @JsonSubTypes({
                @JsonSubTypes.Type(value = OrderPaidEvent.class, name = EventType.Types.ORDER_PAID)
        })
        EventMessage payload
) {
}
