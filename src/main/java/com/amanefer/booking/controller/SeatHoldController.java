package com.amanefer.booking.controller;

import com.amanefer.booking.service.SeatHoldService;
import com.amanefer.common.booking.SeatHoldRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
public class SeatHoldController {

    private final SeatHoldService seatHoldService;

    @PostMapping("/events/{eventId}/seats/{seatId}/hold")
    public boolean holdSeat(
            @PathVariable("eventId") UUID eventId,
            @PathVariable("seatId") Long seatId,
            @RequestBody SeatHoldRequest request
    ) {
        return seatHoldService.holdSeat(eventId, seatId, request.userId());
    }
}
