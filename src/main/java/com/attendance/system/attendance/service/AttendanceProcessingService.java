package com.attendance.system.attendance.service;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.attendance.system.attendance.model.AttendanceDayStatus;
import com.attendance.system.attendance.model.AttendanceRecord;
import com.attendance.system.attendance.model.SwipeDirection;
import com.attendance.system.attendance.model.SwipeHistory;
import com.attendance.system.attendance.repo.AttendanceRecordRepository;
import com.attendance.system.attendance.repo.SwipeHistoryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AttendanceProcessingService {

	private final SwipeHistoryRepository swipeHistoryRepository;
	private final AttendanceRecordRepository attendanceRecordRepository;
	private final AttendanceCalculator attendanceCalculator;

	@Transactional
	public int processPending(int maxEmployeeDates) {
		List<Object[]> keys = swipeHistoryRepository.findPendingEmployeeDates();
		int processed = 0;

		for (Object[] row : keys) {
			if (processed >= maxEmployeeDates) {
				break;
			}
			String employeeId = (String) row[0];
			LocalDate swipeDate = (LocalDate) row[1];
			boolean did = processEmployeeDate(employeeId, swipeDate);
			if (did) {
				processed++;
			}
		}

		return processed;
	}

	@Transactional
	public boolean processEmployeeDate(String employeeId, LocalDate date) {
		List<SwipeHistory> pending = swipeHistoryRepository.findPendingForEmployeeDate(employeeId, date);
		if (pending.isEmpty()) {
			return false;
		}

		Instant firstIn = null;
		Instant lastOut = null;

		for (SwipeHistory h : pending) {
			if (h.getDirection() == SwipeDirection.IN) {
				if (firstIn == null || h.getSwipeTime().isBefore(firstIn)) {
					firstIn = h.getSwipeTime();
				}
			} else if (h.getDirection() == SwipeDirection.OUT) {
				if (lastOut == null || h.getSwipeTime().isAfter(lastOut)) {
					lastOut = h.getSwipeTime();
				}
			}
		}

		long workedMinutes = attendanceCalculator.minutesBetween(firstIn, lastOut);
		AttendanceDayStatus status = attendanceCalculator.calculateStatus(workedMinutes);

		AttendanceRecord record = attendanceRecordRepository
				.findByEmployeeIdAndAttendanceDate(employeeId, date)
				.orElseGet(AttendanceRecord::new);

		record.setEmployeeId(employeeId);
		record.setAttendanceDate(date);
		record.setFirstIn(firstIn);
		record.setLastOut(lastOut);
		record.setWorkedMinutes(workedMinutes);
		record.setDayStatus(status);
		record.setUpdatedAt(Instant.now());

		if (record.getCreatedAt() == null) {
			record.setCreatedAt(Instant.now());
		}

		attendanceRecordRepository.save(record);

		Instant processedAt = Instant.now();
		List<SwipeHistory> toUpdate = new ArrayList<>(pending.size());
		for (SwipeHistory h : pending) {
			h.setProcessed(true);
			h.setProcessedAt(processedAt);
			toUpdate.add(h);
		}
		swipeHistoryRepository.saveAll(toUpdate);

		return true;
	}
}

