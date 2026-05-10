package com.attendance.system.attendance.api;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.attendance.system.attendance.api.dto.SwipeRequest;
import com.attendance.system.attendance.api.dto.SwipeResponse;
import com.attendance.system.attendance.model.SwipeHistory;
import com.attendance.system.attendance.service.SwipeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/swipes")
@RequiredArgsConstructor
public class SwipeController {

	private final SwipeService swipeService;

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public SwipeResponse swipe(@Valid @RequestBody SwipeRequest request) {
		SwipeHistory saved = swipeService.recordSwipe(request);
		return new SwipeResponse(
				saved.getId(),
				saved.getEmployeeId(),
				saved.getCardId(),
				saved.getDirection(),
				saved.getSwipeTime(),
				saved.getSwipeDate()
		);
	}
}

