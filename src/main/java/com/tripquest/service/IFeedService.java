package com.tripquest.service;

import com.tripquest.dto.TripCardDto;
import com.tripquest.dto.TripResponseDto;
import java.util.List;

public interface IFeedService {
	List<TripCardDto> getPublicFeed();
	TripResponseDto getPublicTripDetails(Long tripId);
}