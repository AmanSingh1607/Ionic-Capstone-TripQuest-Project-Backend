package com.tripquest.dto;

import com.tripquest.enums.TripStatus;
import lombok.Data;
import java.time.LocalDate;
import java.util.Set;

@Data
public class TripResponseDto {
	private Long id;
	private String caption;
	private Integer rating;
	private String imageUrl;
	private LocalDate startDate;
	private LocalDate endDate;
	private TripStatus status;
	private boolean featured;
	private UserDto user;
	private DestinationDto destination;
	private Set<TripSectionDto> sections;
}