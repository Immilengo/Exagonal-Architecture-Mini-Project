package com.booking.booking.application.usecase;

import com.booking.booking.domain.model.Booking;
import com.booking.booking.domain.port.BookingRepository;

import java.time.LocalDate;

public class CreateBookingUseCase {
    private final BookingRepository repository;
    public  CreateBookingUseCase(BookingRepository repository){
        this.repository=repository;
    }

    public Booking execute(String guestName, LocalDate date){
        Booking booking=new Booking(guestName, date);
        return repository.save(booking);
    }
}

//Nenhuma dependencia externa
//Facil de testar
//Refatoravel sem medo