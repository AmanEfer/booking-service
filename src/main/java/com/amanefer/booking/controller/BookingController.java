package com.amanefer.booking.controller;

import com.amanefer.booking.dto.SeatSelectionRequest;
import com.amanefer.booking.model.SeatHold;
import com.amanefer.booking.service.BookingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public boolean holdSeat(@RequestBody SeatSelectionRequest request) {
        log.info(
                "BookingController.holdSeat():request=[userId={}, eventId={}, seatId={}]",
                request.userId(), request.eventId(), request.seatId()
        );
        var holdSeat = bookingService.holdSeat(request);
        log.info("BookingController.holdSeat():response={}", holdSeat);

        return holdSeat;
    }

    @GetMapping("/events/{eventId}/seats/{seatId}")
    public Optional<SeatHold> getSeat(
            @PathVariable("eventId") UUID eventId,
            @PathVariable("seatId") Long seatId
    ) {
        log.info("BookingController.getSeat():request=[eventId={}, seatId={}]", eventId, seatId);
        var seat = bookingService.getSeat(eventId, seatId);
        log.info("BookingController.getSeat():response=[{}]", seat);

        return seat;
    }

    @DeleteMapping("/events/{eventId}/seats/{seatId}")
    public void releaseSeat(@PathVariable("eventId") UUID eventId,
                            @PathVariable("seatId") Long seatId) {
        log.info("BookingController.releaseSeat():[eventId={}, seatId={}]", eventId, seatId);
        bookingService.releaseSeat(eventId, seatId);
    }
}
