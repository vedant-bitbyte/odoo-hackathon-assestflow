package com.assetflow.notification.controller;

import com.assetflow.notification.service.NotificationService;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for notification operations within the Asset Operations module.
 * <p>
 * Exposes HTTP endpoints for managing and delivering operational notifications.
 * Endpoint mappings will be defined here once business requirements are finalized.
 * </p>
 */
@RestController
public class NotificationController {

    private final NotificationService notificationService;

    /**
     * Constructs the controller with its required service dependency.
     *
     * @param notificationService service layer for notification operations
     */
    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }
}
