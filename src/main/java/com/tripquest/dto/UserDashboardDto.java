package com.tripquest.dto;

import lombok.Builder;
import lombok.Data;
import java.util.Map;

@Data
@Builder
public class UserDashboardDto {
	private long totalTrips;
	private long featuredTripsCount;
	private Map<String, Long> tripsByCategory;
}