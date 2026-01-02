package com.booking.booking.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataBookingRepository  extends JpaRepository<BookingEntity,String> {

}
