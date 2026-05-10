package com.attendance.system.attendance.api.dto;

import java.time.Instant;
import java.time.LocalDate;

import com.attendance.system.attendance.model.SwipeDirection;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class SwipeResponse {
	private final Long id;
	private final String employeeId;
	private final String cardId;
	private final SwipeDirection direction;
	private final Instant swipeTime;
	private final LocalDate swipeDate;
}

