package com.attendance.system.attendance.api.dto;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import com.attendance.system.attendance.model.AttendanceDayStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AttendanceDashboardResponse {
	private final String employeeId;
	private final LocalDate from;
	private final LocalDate to;
	private final Map<AttendanceDayStatus, Long> summary;
	private final List<AttendanceRecordDto> records;
}

