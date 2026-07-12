package com.assetflow.notification.repository;

<<<<<<< HEAD
import com.assetflow.notification.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data JPA repository for {@link Notification} entities.
 * <p>
 * Provides CRUD and query capabilities for persisted notification records.
 * Custom query methods will be added as data access requirements emerge.
 * </p>
 */
public interface NotificationRepository extends JpaRepository<Notification, Long> {
=======
import org.springframework.data.jpa.repository.JpaRepository;

import com.assetflow.notification.entity.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

>>>>>>> main
}
