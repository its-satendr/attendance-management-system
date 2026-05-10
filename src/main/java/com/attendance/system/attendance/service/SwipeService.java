package com.attendance.system.attendance.service;

import java.time.Instant;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.attendance.system.attendance.api.dto.SwipeRequest;
import com.attendance.system.attendance.model.SwipeHistory;
import com.attendance.system.attendance.repo.SwipeHistoryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SwipeService {

	private final SwipeHistoryRepository swipeHistoryRepository;

	@Transactional
	public SwipeHistory recordSwipe(SwipeRequest request) {
		SwipeHistory h = new SwipeHistory();
		h.setEmployeeId(request.getEmployeeId().trim());
		h.setCardId(request.getCardId().trim());
		h.setDirection(request.getDirection());
		h.setSwipeTime(request.getSwipeTime() != null ? request.getSwipeTime() : Instant.now());
		return swipeHistoryRepository.save(h);
	}
}

