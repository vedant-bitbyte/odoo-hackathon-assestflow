package com.assetflow.booking.repository;

import com.assetflow.booking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA repository for {@link Booking} entities.
 * <p>
 * Provides CRUD and query capabilities for persisted booking records.
 * Custom query methods will be added as data access requirements emerge.
 * </p>
 */
public interface BookingRepository extends JpaRepository<Booking, Long> {
}
