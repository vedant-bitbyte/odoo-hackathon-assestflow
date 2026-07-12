package com.assetflow.notification.service;

import com.assetflow.notification.repository.NotificationRepository;
import org.springframework.stereotype.Service;

/**
 * Default implementation of {@link NotificationService}.
 * <p>
 * Orchestrates notification-related business logic and delegates data access
 * to the repository layer.
 * </p>
 */
@Service
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;

    /**
     * Constructs the service with its required repository dependency.
     *
     * @param notificationRepository persistence layer for notification entities
     */
    public NotificationServiceImpl(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }
}
