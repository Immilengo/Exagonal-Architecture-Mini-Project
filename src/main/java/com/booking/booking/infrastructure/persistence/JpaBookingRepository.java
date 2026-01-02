package com.booking.booking.infrastructure.persistence;

import com.booking.booking.domain.model.Booking;
import com.booking.booking.domain.port.BookingRepository;
import org.springframework.stereotype.Repository;

@Repository
public class JpaBookingRepository implements BookingRepository {
    private final SpringDataBookingRepository jpa;

    public JpaBookingRepository(SpringDataBookingRepository jpa) {
        this.jpa = jpa;
    }

    /**
     * @param booking
     * @return
     */
    @Override
    public Booking save(Booking booking) {
        BookingEntity entity=new BookingEntity(
                booking.getId(),
                booking.getGuestName(),
                booking.getDate()
        );
        jpa.save(entity);
        return booking;
    }
}
//Adapter implementa a porta
//Se amanha muda JPA->JDBC, o dominio nem percebe.