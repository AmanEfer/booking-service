package com.amanefer.booking.service;

import com.amanefer.booking.model.SeatHold;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.convert.DurationUnit;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SeatHoldService {

    public static final String SEAT_HOLD_KEY = "seat-hold:%s:%d";

    //TODO изменить время удержания брони с 20 секунд до 10 минут
    @Value("${app.seats.hold-ttl}")
    @DurationUnit(ChronoUnit.SECONDS)
    private final Duration ttl;

    private final RedisTemplate<String, SeatHold> redisTemplate;

    public boolean holdSeat(UUID eventId, Long seatId, UUID userID) {
        var key = obtainKey(eventId, seatId);

        Boolean isSuccess = redisTemplate.opsForValue()
                .setIfAbsent(
                        key,
                        new SeatHold(userID, Instant.now()),
                        ttl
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
