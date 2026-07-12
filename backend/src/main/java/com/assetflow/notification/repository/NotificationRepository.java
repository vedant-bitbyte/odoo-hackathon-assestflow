package com.assetflow.notification.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.assetflow.notification.entity.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

}
