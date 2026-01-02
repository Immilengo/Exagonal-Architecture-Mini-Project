package com.booking.booking.web;

import java.time.LocalDate;

public record CreateBookingRequest(
        String id,
        String guestName,
        LocalDate date
) {}
