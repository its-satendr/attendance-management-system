package com.attendance.system.attendance.repo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.attendance.system.attendance.model.SwipeHistory;

public interface SwipeHistoryRepository extends JpaRepository<SwipeHistory, Long> {

	List<SwipeHistory> findByEmployeeIdAndSwipeDateAndProcessedOrderBySwipeTimeAsc(
			String employeeId,
			LocalDate swipeDate,
			boolean processed
	);

	@Query("""
			select distinct h.employeeId, h.swipeDate
			from SwipeHistory h
			where h.processed = false
			order by h.employeeId, h.swipeDate
			""")
	List<Object[]> findPendingEmployeeDates();

	@Query("""
			select h
			from SwipeHistory h
			where h.employeeId = :employeeId
			  and h.swipeDate = :swipeDate
			  and h.processed = false
			order by h.swipeTime asc
			""")
	List<SwipeHistory> findPendingForEmployeeDate(
			@Param("employeeId") String employeeId,
			@Param("swipeDate") LocalDate swipeDate
	);
}

