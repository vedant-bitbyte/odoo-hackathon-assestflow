package com.assetflow.booking.service;

import com.assetflow.booking.repository.BookingRepository;
import org.springframework.stereotype.Service;

/**
 * Default implementation of {@link BookingService}.
 * <p>
 * Orchestrates booking-related business logic and delegates data access
 * to the repository layer.
 * </p>
 */
@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;

    /**
     * Constructs the service with its required repository dependency.
     *
     * @param bookingRepository persistence layer for booking entities
     */
    public BookingServiceImpl(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }
}
