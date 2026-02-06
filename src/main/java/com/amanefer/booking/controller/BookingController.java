package com.amanefer.booking.controller;

import com.amanefer.booking.dto.SeatSelectionRequest;
import com.amanefer.booking.model.SeatHold;
import com.amanefer.booking.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public boolean holdSeat(@RequestBody SeatSelectionRequest request) {
        return bookingService.holdSeat(request);
    }

    @GetMapping("/events/{eventId}/seats/{seatId}")
    public Optional<SeatHold> getSeat(
            @PathVariable("eventId") UUID eventId,
            @PathVariable("seatId") Long seatId
    ) {
        return bookingService.getSeat(eventId, seatId);
    }

    @DeleteMapping("/events/{eventId}/seats/{seatId}")
    public void releaseSeat(@PathVariable("eventId") UUID eventId,
                            @PathVariable("seatId") Long seatId) {
        bookingService.releaseSeat(eventId, seatId);
    }
}
