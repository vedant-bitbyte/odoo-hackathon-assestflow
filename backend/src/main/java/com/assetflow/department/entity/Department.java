package com.assetflow.department.entity;

import com.assetflow.common.entity.BaseEntity;
import com.assetflow.user.entity.User;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "departments")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Department extends BaseEntity {

	@NotBlank
	@Column(nullable = false, length = 150)
	private String name;

	@NotBlank
	@Column(nullable = false, unique = true, length = 50)
	private String code;

	@Column(length = 500)
	private String description;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "parent_department_id")
	private Department parentDepartment;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "head_user_id")
	private User head;

}
