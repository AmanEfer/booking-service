package com.amanefer.booking.service;

import com.amanefer.booking.config.props.BookingProperties;
import com.amanefer.booking.model.SeatHold;
import com.amanefer.common.dto.SeatSelectionRequest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class SeatHoldService {

    public static final String SEAT_HOLD_KEY = "seat-hold:%s:%d";

    //TODO изменить время удержания брони с 20 секунд до 10 минут
    private final BookingProperties properties;
    private final RedisTemplate<String, SeatHold> redisTemplate;

    public SeatHoldService(BookingProperties properties, RedisTemplate<String, SeatHold> redisTemplate) {
        this.properties = properties;
        this.redisTemplate = redisTemplate;
    }

    public boolean holdSeat(SeatSelectionRequest request) {
        var key = obtainKey(request.eventId(), request.seatId());

        Boolean isSuccess = redisTemplate.opsForValue()
                .setIfAbsent(
                        key,
                        new SeatHold(request.userId(), Instant.now()),
                        properties.holdTtl()
                );

        return Boolean.TRUE.equals(isSuccess);
    }

    public void releaseSeat(UUID eventId, Long seatId) {
        redisTemplate.delete(obtainKey(eventId, seatId));
    }

    public Optional<SeatHold> getSeat(UUID eventId, Long seatId) {
        return Optional.ofNullable(
                redisTemplate.opsForValue()
                        .get(obtainKey(eventId, seatId))
        );
    }

    private String obtainKey(UUID eventId, Long seatId) {
        return SEAT_HOLD_KEY.formatted(eventId, seatId);
    }
}
