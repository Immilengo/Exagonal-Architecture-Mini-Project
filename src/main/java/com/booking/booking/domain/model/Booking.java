package com.booking.booking.domain.model;

import java.time.LocalDate;
import java.util.UUID;

//Java puro- o dominio nao conhece a framework e a framekork nao conhece o dominio
public class Booking {
    private final String id;
    private final String guestName;
    private final LocalDate date;

    public Booking(String guestName,LocalDate date){
        if(guestName==null || guestName.isBlank()){
            throw new IllegalArgumentException("Guest Name is Required");
        }
        if (date.isBefore(LocalDate.now())){
            throw  new IllegalArgumentException("Booking date must be in the future");
        }
        this.id= UUID.randomUUID().toString();
        this.guestName=guestName;
        this.date=date;
    }

    public LocalDate getDate() {
        return date;
    }
    public String getGuestName() {
        return guestName;
    }
    public String getId() {
        return id;
    }
}
//Zero Spring
//Zero JPA
//Regra de negocio explicita