package com.tripquest.service;

import com.tripquest.dto.TripCardDto;
import com.tripquest.dto.TripRequest;
import com.tripquest.dto.TripResponseDto;
import com.tripquest.enums.TripStatus;
import java.util.List;

public interface ITripService {
	TripResponseDto createTrip(TripRequest request, String userEmail);
	TripResponseDto updateTrip(Long tripId, TripRequest request, String userEmail);
	void deleteTrip(Long tripId, String userEmail);
	TripResponseDto getMyTripById(Long tripId, String userEmail);
	List<TripResponseDto> getMyTrips(String userEmail, TripStatus status);
	void submitTripForApproval(Long tripId, String userEmail);
}