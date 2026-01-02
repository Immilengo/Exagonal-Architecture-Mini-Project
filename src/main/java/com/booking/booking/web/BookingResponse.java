package com.booking.booking.web;

import java.time.LocalDate;

public record BookingResponse(
        String id,
        String guestName,
        LocalDate date
) {}
