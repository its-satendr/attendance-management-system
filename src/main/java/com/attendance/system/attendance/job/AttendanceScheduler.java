package com.attendance.system.attendance.job;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.attendance.system.attendance.service.AttendanceProcessingService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class AttendanceScheduler {

	private final AttendanceProcessingService attendanceProcessingService;

	/**
	 * Runs every minute and processes a limited number of employee-date buckets
	 * to keep each run small and safe.
	 */
	@Scheduled(fixedDelayString = "${attendance.processing.fixed-delay-ms:60000}")
	public void process() {
		int maxEmployeeDates = Integer.parseInt(System.getProperty("attendance.processing.max-employee-dates", "200"));
		attendanceProcessingService.processPending(maxEmployeeDates);
	}
}

