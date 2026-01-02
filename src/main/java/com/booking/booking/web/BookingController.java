package com.booking.booking.web;

import com.booking.booking.application.usecase.CreateBookingUseCase;
import com.booking.booking.domain.model.Booking;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bookings")
public class BookingController {
    private final CreateBookingUseCase useCase;

    public BookingController(CreateBookingUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping
    public ResponseEntity<BookingResponse> create(CreateBookingRequest request){
        Booking booking=useCase.execute(
                request.guestName(),
                request.date()
        );
        return ResponseEntity.ok(new BookingResponse(
                booking.getId(),
                booking.getGuestName(),
                booking.getDate()
        ));
    }
}
//HTTP nao entra no dominio
//dominio nao retorna Http