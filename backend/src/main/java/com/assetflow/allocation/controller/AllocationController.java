package com.assetflow.allocation.controller;

import com.assetflow.allocation.service.AllocationService;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for asset allocation operations within the Asset Operations module.
 * <p>
 * Exposes HTTP endpoints for creating, updating, and querying asset allocations.
 * Endpoint mappings will be defined here once business requirements are finalized.
 * </p>
 */
@RestController
public class AllocationController {

    private final AllocationService allocationService;

    /**
     * Constructs the controller with its required service dependency.
     *
     * @param allocationService service layer for allocation operations
     */
    public AllocationController(AllocationService allocationService) {
        this.allocationService = allocationService;
    }
}
