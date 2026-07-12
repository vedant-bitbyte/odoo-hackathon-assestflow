package com.assetflow.transfer.repository;

import com.assetflow.transfer.entity.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA repository for {@link Transfer} entities.
 * <p>
 * Provides CRUD and query capabilities for persisted transfer records.
 * Custom query methods will be added as data access requirements emerge.
 * </p>
 */
public interface TransferRepository extends JpaRepository<Transfer, Long> {
}
