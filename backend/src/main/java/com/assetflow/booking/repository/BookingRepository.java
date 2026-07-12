package com.assetflow.booking.repository;

<<<<<<< HEAD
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
=======
import org.springframework.data.jpa.repository.JpaRepository;

import com.assetflow.booking.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {

>>>>>>> main
}
