package com.tripquest.service.impl;

import com.tripquest.dto.TripResponseDto;
import com.tripquest.entity.Trip;
import com.tripquest.enums.TripStatus;
import com.tripquest.exception.ResourceNotFoundException;
import com.tripquest.mapper.TripMapper;
import com.tripquest.repository.TripRepository;
import com.tripquest.service.IAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements IAdminService {

	private final TripRepository tripRepository;
	private final TripMapper tripMapper;

	@Override
	public List<TripResponseDto> getAllTrips(TripStatus status) {
		List<Trip> trips;
		if (status != null) {
			trips = tripRepository.findByStatus(status);
		} else {
			trips = tripRepository.findAll();
		}

		return trips.stream()
				.map(tripMapper::tripToTripResponseDto)
				.collect(Collectors.toList());
	}

	@Override
	@Transactional
	public void approveTrip(Long tripId) {
		Trip trip = findTripById(tripId);
		trip.setStatus(TripStatus.APPROVED);
		tripRepository.save(trip);
	}

	@Override
	@Transactional
	public void rejectTrip(Long tripId) {
		Trip trip = findTripById(tripId);
		trip.setStatus(TripStatus.REJECTED);
		tripRepository.save(trip);
	}

	@Override
	@Transactional
	public void featureTrip(Long tripId, boolean feature) {
		Trip trip = findTripById(tripId);
		trip.setFeatured(feature);
		tripRepository.save(trip);
	}

	private Trip findTripById(Long id) {
		return tripRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Trip", "id", id));
	}
}