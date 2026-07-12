package com.assetflow.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.assetflow.booking.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {

}
