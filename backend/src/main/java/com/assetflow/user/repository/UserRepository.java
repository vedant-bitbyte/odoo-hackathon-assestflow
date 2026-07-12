package com.assetflow.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.assetflow.user.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
