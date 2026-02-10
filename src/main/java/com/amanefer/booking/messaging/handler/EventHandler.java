package com.amanefer.booking.messaging.handler;

import com.amanefer.booking.dto.messaging.EventMessage;

public interface EventHandler<T extends EventMessage> {

    Class<T> getSupportedType();

    void handle(T event);
}
