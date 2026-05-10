package com.attendance.system.attendance.api.dto;

import java.time.Instant;

import com.attendance.system.attendance.model.SwipeDirection;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SwipeRequest {

	@NotBlank
	private String employeeId;

	@NotBlank
	private String cardId;

	@NotNull
	private SwipeDirection direction;

	/**
	 * Optional. If omitted, server time will be used.
	 */
	private Instant swipeTime;
}

