package com.tripquest.service.impl;

import com.tripquest.dto.TripCardDto;
import com.tripquest.dto.TripResponseDto;
import com.tripquest.entity.Trip;
import com.tripquest.enums.TripStatus;
import com.tripquest.exception.ResourceNotFoundException;
import com.tripquest.mapper.TripMapper;
import com.tripquest.repository.TripRepository;
import com.tripquest.service.IFeedService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FeedServiceImpl implements IFeedService {

	private final TripRepository tripRepository;
	private final TripMapper tripMapper;

	@Override
	public List<TripCardDto> getPublicFeed() {
		List<Trip> feedTrips = tripRepository.findByStatus(TripStatus.APPROVED);
		
		return feedTrips.stream()
				.map(tripMapper::tripToTripCardDto)
				.collect(Collectors.toList());
	}

	@Override
	public TripResponseDto getPublicTripDetails(Long tripId) {
		Trip trip = tripRepository.findById(tripId)
				.orElseThrow(() -> new ResourceNotFoundException("Trip", "id", tripId));

		if (trip.getStatus() != TripStatus.APPROVED) {
			throw new ResourceNotFoundException("Trip", "id", tripId);
		}

		return tripMapper.tripToTripResponseDto(trip);
	}
}