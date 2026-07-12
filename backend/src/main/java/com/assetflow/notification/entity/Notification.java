package com.assetflow.notification.entity;

import java.time.LocalDateTime;

import com.assetflow.common.entity.BaseEntity;
import com.assetflow.user.entity.User;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "notifications")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Notification extends BaseEntity {

	@NotNull
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	@NotBlank
	@Column(nullable = false, length = 200)
	private String title;

	@NotBlank
	@Column(nullable = false, length = 1000)
	private String message;

	@Column(length = 50)
	private String type;

	@NotNull
	@Column(nullable = false)
	private Boolean read;

	@NotNull
	@Column(nullable = false)
	private LocalDateTime sentAt;

}
