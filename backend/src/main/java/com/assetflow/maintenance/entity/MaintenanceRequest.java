package com.assetflow.maintenance.entity;

import java.time.LocalDateTime;

import com.assetflow.asset.entity.Asset;
import com.assetflow.common.constant.MaintenancePriority;
import com.assetflow.common.constant.MaintenanceStatus;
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
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "maintenance_requests")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class MaintenanceRequest extends BaseEntity {

	@NotNull
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "asset_id", nullable = false)
	private Asset asset;

	@NotNull
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "reported_by_user_id", nullable = false)
	private User reportedBy;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "approved_by_user_id")
	private User approvedBy;

	@NotBlank
	@Column(nullable = false, length = 200)
	private String title;

	@Column(length = 2000)
	private String description;

	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private MaintenanceStatus status;

	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private MaintenancePriority priority;

	@NotNull
	@Column(nullable = false)
	private LocalDateTime reportedAt;

	private LocalDateTime resolvedAt;

	@Column(length = 1000)
	private String resolutionNotes;

}
