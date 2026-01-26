package com.amanefer.booking.controller;

import com.amanefer.booking.dto.SeatSelectionRequest;
import com.amanefer.booking.service.SeatHoldService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
public class SeatHoldController {

    private final SeatHoldService seatHoldService;

    @PostMapping
    public boolean holdSeat(@RequestBody SeatSelectionRequest request) {
        return seatHoldService.holdSeat(request);
    }
}
