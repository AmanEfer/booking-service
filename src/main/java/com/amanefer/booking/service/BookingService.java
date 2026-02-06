package com.amanefer.booking.service;

import com.amanefer.booking.config.props.BookingProperties;
import com.amanefer.booking.dto.SeatSelectionRequest;
import com.amanefer.booking.model.SeatHold;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
public class BookingService {

    public static final String SEAT_HOLD_KEY = "seat-hold:%s:%d";

    private final BookingProperties properties;
    private final RedisTemplate<String, SeatHold> redisTemplate;

    public BookingService(BookingProperties properties, RedisTemplate<String, SeatHold> redisTemplate) {
        this.properties = properties;
        this.redisTemplate = redisTemplate;
    }

    public boolean holdSeat(SeatSelectionRequest request) {
        log.info("Received request for hold a seat with: userId={}, eventId={}, seatId={}",
                request.userId(), request.eventId(), request.seatId());

        var key = obtainKey(request.eventId(), request.seatId());
        var value = new SeatHold(request.userId(), Instant.now());

        Boolean isSuccess = redisTemplate.opsForValue()
                .setIfAbsent(key, value, properties.holdTtl());

        log.info("Seat holding is succeeded: {}", isSuccess);

        return Boolean.TRUE.equals(isSuccess);
    }

    public void releaseSeat(UUID eventId, Long seatId) {
        log.info("Received request to delete seat with: eventId={}, seatId={}", eventId, seatId);

        redisTemplate.delete(obtainKey(eventId, seatId));

        log.info("Seat was released: seatId={}", seatId);
    }

    public Optional<SeatHold> getSeat(UUID eventId, Long seatId) {
        log.info("Received request to get seat with: eventId={}, seatId={}", eventId, seatId);

        return Optional.ofNullable(
                redisTemplate.opsForValue()
                        .get(obtainKey(eventId, seatId))
        );
    }

    private String obtainKey(UUID eventId, Long seatId) {
        return SEAT_HOLD_KEY.formatted(eventId, seatId);
    }
}
