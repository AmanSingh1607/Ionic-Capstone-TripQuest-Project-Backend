package com.tripquest.dto;

import lombok.Data;
import java.time.Instant;

@Data
public class ErrorDetails {
	private Instant timestamp;
	private String message;
	private String details;
	private String path;

	public ErrorDetails(Instant timestamp, String message, String details, String path) {
		super();
		this.timestamp = timestamp;
		this.message = message;
		this.details = details;
		this.path = path;
	}
}