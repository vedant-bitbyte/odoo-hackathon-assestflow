package com.assetflow.maintenance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.assetflow.maintenance.entity.MaintenanceRequest;

public interface MaintenanceRequestRepository extends JpaRepository<MaintenanceRequest, Long> {

}
