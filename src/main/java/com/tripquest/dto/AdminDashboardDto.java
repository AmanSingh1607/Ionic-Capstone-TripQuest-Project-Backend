package com.tripquest.dto;

import lombok.Builder;
import lombok.Data;
import java.util.Map;

@Data
@Builder
public class AdminDashboardDto {
	private long totalUsers;
	private long totalTrips;
	private long pendingTrips;
	private long approvedTrips;
	private long rejectedTrips;
	private Map<String, Long> tripsByCategory;
}