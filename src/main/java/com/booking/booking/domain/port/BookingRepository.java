package com.booking.booking.domain.port;

import com.booking.booking.domain.model.Booking;
//Porta de saida
//o Dominio decide o que precisa, nao como eh feito

public interface BookingRepository {
    Booking save(Booking booking);
}
