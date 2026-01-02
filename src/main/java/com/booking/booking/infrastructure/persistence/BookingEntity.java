package com.booking.booking.infrastructure.persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.LocalDate;

//Soh JPA aqui
@Entity
public class BookingEntity {
    @Id
    private String id;
    private String guestName;
    private LocalDate date;

    protected BookingEntity(){}
    public BookingEntity( String id, String guestName, LocalDate date) {
        this.date = date;
        this.guestName = guestName;
        this.id = id;
    }


    public String getId() {
        return id;
    }
    public String getGuestName() {
        return guestName;
    }
    public LocalDate getDate() {
        return date;
    }
}
