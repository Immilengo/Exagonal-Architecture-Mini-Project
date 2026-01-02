package com.booking.booking.config;

import com.booking.booking.application.usecase.CreateBookingUseCase;
import com.booking.booking.domain.port.BookingRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BookingConfig {
    @Bean
    CreateBookingUseCase createBookingUseCase(BookingRepository repository){
        return new CreateBookingUseCase(repository);
    }
}
//Spring soh orquestra dependencias