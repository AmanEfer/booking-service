package com.amanefer.booking.artemis.handler;

import com.amanefer.booking.dto.jms.EventMessage;

public interface EventHandler<T extends EventMessage> {

    Class<T> getSupportedType();

    void handle(T event);
}
