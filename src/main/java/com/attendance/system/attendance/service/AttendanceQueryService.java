package com.attendance.system.attendance.service;

import java.time.LocalDate;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.attendance.system.attendance.api.dto.AttendanceDashboardResponse;
import com.attendance.system.attendance.api.dto.AttendanceRecordDto;
import com.attendance.system.attendance.model.AttendanceDayStatus;
import com.attendance.system.attendance.model.AttendanceRecord;
import com.attendance.system.attendance.repo.AttendanceRecordRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AttendanceQueryService {

	private final AttendanceRecordRepository attendanceRecordRepository;

	@Transactional(readOnly = true)
	public AttendanceDashboardResponse getDashboard(String employeeId, LocalDate from, LocalDate to) {
		List<AttendanceRecord> records = attendanceRecordRepository
				.findByEmployeeIdAndAttendanceDateBetweenOrderByAttendanceDateDesc(employeeId, from, to);

		Map<AttendanceDayStatus, Long> summary = new EnumMap<>(AttendanceDayStatus.class);
		for (AttendanceDayStatus s : AttendanceDayStatus.values()) {
			summary.put(s, 0L);
		}
		for (AttendanceRecord r : records) {
			summary.computeIfPresent(r.getDayStatus(), (k, v) -> v + 1);
		}

		List<AttendanceRecordDto> dtos = records.stream()
				.map(r -> new AttendanceRecordDto(
						r.getAttendanceDate(),
						r.getFirstIn(),
						r.getLastOut(),
						r.getWorkedMinutes(),
						r.getDayStatus()
				))
				.collect(Collectors.toList());

		return new AttendanceDashboardResponse(employeeId, from, to, summary, dtos);
	}
}

