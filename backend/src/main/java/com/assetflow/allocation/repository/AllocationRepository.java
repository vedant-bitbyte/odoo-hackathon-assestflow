package com.assetflow.allocation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.assetflow.allocation.entity.Allocation;

public interface AllocationRepository extends JpaRepository<Allocation, Long> {

}
