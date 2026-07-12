package com.assetflow.asset.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.assetflow.common.constant.AssetCondition;
import com.assetflow.common.constant.AssetStatus;
import com.assetflow.common.entity.BaseEntity;
import com.assetflow.user.entity.User;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
@Table(name = "assets")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Asset extends BaseEntity {

	@NotBlank
	@Column(nullable = false, unique = true, length = 50)
	private String assetTag;

	@NotBlank
	@Column(nullable = false, length = 200)
	private String name;

	@Column(length = 1000)
	private String description;

	@Column(length = 100)
	private String serialNumber;

	private LocalDate purchaseDate;

	@Positive
	@Column(precision = 15, scale = 2)
	private BigDecimal purchaseCost;

	private LocalDate warrantyExpiry;

	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 30)
	private AssetStatus status;

	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private AssetCondition condition;

	@Column(length = 200)
	private String location;

	@NotNull
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "category_id", nullable = false)
	private AssetCategory category;

	@NotNull
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "created_by_user_id", nullable = false)
	private User createdBy;

}
