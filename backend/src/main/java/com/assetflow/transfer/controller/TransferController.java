package com.assetflow.transfer.controller;

import com.assetflow.transfer.service.TransferService;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for asset transfer operations within the Asset Operations module.
 * <p>
 * Exposes HTTP endpoints for moving asset custody between locations or owners.
 * Endpoint mappings will be defined here once business requirements are finalized.
 * </p>
 */
@RestController
public class TransferController {

    private final TransferService transferService;

    /**
     * Constructs the controller with its required service dependency.
     *
     * @param transferService service layer for transfer operations
     */
    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }
}
