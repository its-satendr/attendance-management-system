package com.attendance.system.attendance.model;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(
		name = "swipe_history",
		indexes = {
				@Index(name = "idx_swipe_history_employee_date_processed", columnList = "employee_id,swipe_date,processed"),
				@Index(name = "idx_swipe_history_processed", columnList = "processed")
		}
)
public class SwipeHistory {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "employee_id", nullable = false, length = 64)
	private String employeeId;

	@Column(name = "card_id", nullable = false, length = 64)
	private String cardId;

	@Enumerated(EnumType.STRING)
	@Column(name = "direction", nullable = false, length = 8)
	private SwipeDirection direction;

	@Column(name = "swipe_time", nullable = false)
	private Instant swipeTime;

	@Column(name = "swipe_date", nullable = false)
	private LocalDate swipeDate;

	@Column(name = "processed", nullable = false)
	private boolean processed = false;

	@Column(name = "processed_at")
	private Instant processedAt;

	@PrePersist
	void prePersist() {
		if (swipeTime == null) {
			swipeTime = Instant.now();
		}
		if (swipeDate == null && swipeTime != null) {
			swipeDate = swipeTime.atZone(ZoneId.systemDefault()).toLocalDate();
		}
	}
}

