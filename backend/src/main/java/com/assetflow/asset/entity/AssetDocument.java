package com.assetflow.asset.entity;

import java.time.LocalDateTime;

import com.assetflow.common.entity.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "asset_documents")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class AssetDocument extends BaseEntity {

	@NotBlank
	@Column(nullable = false, length = 255)
	private String fileName;

	@NotBlank
	@Column(nullable = false, length = 500)
	private String fileUrl;

	@Column(length = 100)
	private String fileType;

	@Positive
	private Long fileSize;

	@NotNull
	@Column(nullable = false)
	private LocalDateTime uploadedAt;

	@NotNull
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "asset_id", nullable = false)
	private Asset asset;

}
