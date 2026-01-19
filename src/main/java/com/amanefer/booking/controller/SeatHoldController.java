package com.amanefer.booking.controller;

import com.amanefer.booking.service.SeatHoldService;
import com.amanefer.common.booking.SeatHoldRequest;
import com.amanefer.common.booking.SeatHoldResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<SeatHoldResponse> holdSeat(
            @PathVariable("eventId") UUID eventId,
            @PathVariable("seatId") Long seatId,
            @RequestBody SeatHoldRequest request
    ) {
        boolean isHold = seatHoldService.holdSeat(eventId, seatId, request.userId());

        return isHold
                ? ResponseEntity.ok().body(new SeatHoldResponse(true))
                : ResponseEntity.status(HttpStatus.CONFLICT).body(new SeatHoldResponse(false));
    }
}
