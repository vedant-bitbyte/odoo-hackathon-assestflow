package com.assetflow.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.assetflow.user.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {

}
