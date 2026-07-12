package com.assetflow.notification.entity;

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
 * Placeholder JPA entity representing a notification record.
 * <p>
 * Domain fields and relationships will be added when the notification model
 * is defined. This class exists to wire the persistence layer scaffold.
 * </p>
 */
=======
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

>>>>>>> main
@Entity
@Table(name = "notifications")
@Getter
@Setter
<<<<<<< HEAD
@NoArgsConstructor
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
=======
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

>>>>>>> main
}
