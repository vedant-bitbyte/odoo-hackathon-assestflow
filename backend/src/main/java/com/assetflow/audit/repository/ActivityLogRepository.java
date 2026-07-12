package com.assetflow.audit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.assetflow.audit.entity.ActivityLog;

public interface ActivityLogRepository extends JpaRepository<ActivityLog, Long> {

}
