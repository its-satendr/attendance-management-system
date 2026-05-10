package com.attendance.system.attendance.api;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.attendance.system.attendance.api.dto.AttendanceDashboardResponse;
import com.attendance.system.attendance.service.AttendanceQueryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/employees/{employeeId}/attendance")
@RequiredArgsConstructor
public class AttendanceDashboardController {

	private final AttendanceQueryService attendanceQueryService;

	@GetMapping("/dashboard")
	public AttendanceDashboardResponse dashboard(
			@PathVariable("employeeId") String employeeId,
			@RequestParam(value = "from", required = false)
			@DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
			@RequestParam(value = "to", required = false)
			@DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to
	) {
		LocalDate effectiveTo = (to != null) ? to : LocalDate.now();
		LocalDate effectiveFrom = (from != null) ? from : effectiveTo.minusDays(30);

		if (effectiveFrom.isAfter(effectiveTo)) {
			throw new ResponseStatusException(
					HttpStatus.BAD_REQUEST,
					"Invalid date range: 'from' must be before or equal to 'to'."
			);
		}

		return attendanceQueryService.getDashboard(employeeId, effectiveFrom, effectiveTo);
	}
}
