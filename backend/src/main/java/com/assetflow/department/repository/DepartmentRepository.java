package com.assetflow.department.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.assetflow.department.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

}
