package com.assetflow.allocation.repository;

<<<<<<< HEAD
import com.assetflow.allocation.entity.Allocation;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA repository for {@link Allocation} entities.
 * <p>
 * Provides CRUD and query capabilities for persisted allocation records.
 * Custom query methods will be added as data access requirements emerge.
 * </p>
 */
public interface AllocationRepository extends JpaRepository<Allocation, Long> {
=======
import org.springframework.data.jpa.repository.JpaRepository;

import com.assetflow.allocation.entity.Allocation;

public interface AllocationRepository extends JpaRepository<Allocation, Long> {

>>>>>>> main
}
