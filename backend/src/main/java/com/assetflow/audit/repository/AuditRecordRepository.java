package com.assetflow.audit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.assetflow.audit.entity.AuditRecord;

public interface AuditRecordRepository extends JpaRepository<AuditRecord, Long> {

}
