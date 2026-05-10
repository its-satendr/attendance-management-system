package com.attendance.system.attendance.model;

import java.time.Instant;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(
		name = "attendance",
		uniqueConstraints = {
				@UniqueConstraint(name = "uk_attendance_employee_date", columnNames = { "employee_id", "attendance_date" })
		},
		indexes = {
				@Index(name = "idx_attendance_employee_date", columnList = "employee_id,attendance_date")
		}
)
public class AttendanceRecord {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "employee_id", nullable = false, length = 64)
	private String employeeId;

	@Column(name = "attendance_date", nullable = false)
	private LocalDate attendanceDate;

	@Column(name = "first_in")
	private Instant firstIn;

	@Column(name = "last_out")
	private Instant lastOut;

	@Column(name = "worked_minutes", nullable = false)
	private long workedMinutes;

	@Enumerated(EnumType.STRING)
	@Column(name = "day_status", nullable = false, length = 16)
	private AttendanceDayStatus dayStatus;

	@Column(name = "created_at", nullable = false)
	private Instant createdAt = Instant.now();

	@Column(name = "updated_at", nullable = false)
	private Instant updatedAt = Instant.now();
}

