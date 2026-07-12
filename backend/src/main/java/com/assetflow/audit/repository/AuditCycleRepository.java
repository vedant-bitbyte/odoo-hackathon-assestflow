package com.assetflow.audit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.assetflow.audit.entity.AuditCycle;

public interface AuditCycleRepository extends JpaRepository<AuditCycle, Long> {

}
