package com.assetflow.allocation.service;

import com.assetflow.allocation.repository.AllocationRepository;
import org.springframework.stereotype.Service;

/**
 * Default implementation of {@link AllocationService}.
 * <p>
 * Orchestrates allocation-related business logic and delegates data access
 * to the repository layer.
 * </p>
 */
@Service
public class AllocationServiceImpl implements AllocationService {

    private final AllocationRepository allocationRepository;

    /**
     * Constructs the service with its required repository dependency.
     *
     * @param allocationRepository persistence layer for allocation entities
     */
    public AllocationServiceImpl(AllocationRepository allocationRepository) {
        this.allocationRepository = allocationRepository;
    }
}
