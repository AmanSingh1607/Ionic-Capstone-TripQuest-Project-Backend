package com.tripquest.service;

import com.tripquest.dto.TripResponseDto;
import com.tripquest.enums.TripStatus;
import java.util.List;

public interface IAdminService {
	List<TripResponseDto> getAllTrips(TripStatus status);
	void approveTrip(Long tripId);
	void rejectTrip(Long tripId);
	void featureTrip(Long tripId, boolean feature);
}