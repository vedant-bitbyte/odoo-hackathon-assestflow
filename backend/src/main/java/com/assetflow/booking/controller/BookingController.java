package com.assetflow.booking.controller;

import com.assetflow.booking.service.BookingService;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for asset booking operations within the Asset Operations module.
 * <p>
 * Exposes HTTP endpoints for reserving assets for a defined time period.
 * Endpoint mappings will be defined here once business requirements are finalized.
 * </p>
 */
@RestController
public class BookingController {

    private final BookingService bookingService;

    /**
     * Constructs the controller with its required service dependency.
     *
     * @param bookingService service layer for booking operations
     */
    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }
}
