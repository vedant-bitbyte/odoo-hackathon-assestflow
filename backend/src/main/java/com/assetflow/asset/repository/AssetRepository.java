package com.assetflow.asset.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.assetflow.asset.entity.Asset;

public interface AssetRepository extends JpaRepository<Asset, Long> {

}
