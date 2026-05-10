package com.attendance.system.attendance.service;

import java.time.Duration;
import java.time.Instant;

import org.springframework.stereotype.Component;

import com.attendance.system.attendance.model.AttendanceDayStatus;

@Component
public class AttendanceCalculator {

	public AttendanceDayStatus calculateStatus(long workedMinutes) {
		double hours = workedMinutes / 60.0;
		if (hours >= 8.0) {
			return AttendanceDayStatus.FULL_DAY;
		}
		if (hours >= 3.0 && hours < 8.0) {
			return AttendanceDayStatus.HALF_DAY;
		}
		if (hours > 1.0 && hours < 3.0) {
			return AttendanceDayStatus.PARTIAL_DAY;
		}
		return AttendanceDayStatus.ABSENT;
	}

	public long minutesBetween(Instant startInclusive, Instant endInclusive) {
		if (startInclusive == null || endInclusive == null) {
			return 0;
		}
		if (!endInclusive.isAfter(startInclusive)) {
			return 0;
		}
		return Duration.between(startInclusive, endInclusive).toMinutes();
	}
}

