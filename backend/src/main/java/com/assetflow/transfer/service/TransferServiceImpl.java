package com.assetflow.transfer.service;

import com.assetflow.transfer.repository.TransferRepository;
import org.springframework.stereotype.Service;

/**
 * Default implementation of {@link TransferService}.
 * <p>
 * Orchestrates transfer-related business logic and delegates data access
 * to the repository layer.
 * </p>
 */
@Service
public class TransferServiceImpl implements TransferService {

    private final TransferRepository transferRepository;

    /**
     * Constructs the service with its required repository dependency.
     *
     * @param transferRepository persistence layer for transfer entities
     */
    public TransferServiceImpl(TransferRepository transferRepository) {
        this.transferRepository = transferRepository;
    }
}
