package com.assetflow.asset.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.assetflow.asset.entity.AssetDocument;

public interface AssetDocumentRepository extends JpaRepository<AssetDocument, Long> {

}
