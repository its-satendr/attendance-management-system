package com.attendance.system.attendance.api.dto;

import java.time.Instant;
import java.time.LocalDate;

import com.attendance.system.attendance.model.AttendanceDayStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AttendanceRecordDto {
	private final LocalDate date;
	private final Instant firstIn;
	private final Instant lastOut;
	private final long workedMinutes;
	private final AttendanceDayStatus status;
}

