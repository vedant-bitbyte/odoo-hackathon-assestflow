package com.assetflow.asset.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.assetflow.asset.entity.AssetCategory;

public interface AssetCategoryRepository extends JpaRepository<AssetCategory, Long> {

}
