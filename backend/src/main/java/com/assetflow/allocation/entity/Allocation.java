package com.assetflow.allocation.entity;

<<<<<<< HEAD
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Placeholder JPA entity representing an asset allocation record.
 * <p>
 * Domain fields and relationships will be added when the allocation model
 * is defined. This class exists to wire the persistence layer scaffold.
 * </p>
 */
=======
import java.time.LocalDate;

import com.assetflow.asset.entity.Asset;
import com.assetflow.common.constant.AllocationStatus;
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
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

>>>>>>> main
@Entity
@Table(name = "allocations")
@Getter
@Setter
<<<<<<< HEAD
@NoArgsConstructor
public class Allocation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
=======
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Allocation extends BaseEntity {

	@NotNull
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "asset_id", nullable = false)
	private Asset asset;

	@NotNull
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	@NotNull
	@Column(nullable = false)
	private LocalDate allocatedDate;

	private LocalDate expectedReturnDate;

	private LocalDate actualReturnDate;

	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private AllocationStatus status;

	@Column(length = 500)
	private String notes;

>>>>>>> main
}
