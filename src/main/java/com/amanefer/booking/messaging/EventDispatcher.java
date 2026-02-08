package com.amanefer.booking.messaging;

import com.amanefer.booking.dto.messaging.EventMessage;
import com.amanefer.booking.messaging.handler.EventHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
@Component
public class EventDispatcher {

    private final Map<Class<? extends EventMessage>, EventHandler<?>> handlers;

    public EventDispatcher(List<EventHandler<?>> handlerList) {
        this.handlers = handlerList.stream()
                .collect(Collectors.toMap(
                        EventHandler::getSupportedType,
                        Function.identity()
                ));
    }

    @SuppressWarnings("unchecked")
    public void dispatch(EventMessage event) {
        EventHandler<EventMessage> handler = (EventHandler<EventMessage>) handlers.get(event.getClass());

        if (handler != null) {
            handler.handle(event);
        } else {
            log.warn("Handler doesn't exist for: event class={}", event.getClass().getName());
        }
    }
}
