package com.tripquest.service.impl;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tripquest.dto.TripRequest;
import com.tripquest.dto.TripResponseDto;
import com.tripquest.dto.TripSectionDto;
import com.tripquest.entity.Destination;
import com.tripquest.entity.Trip;
import com.tripquest.entity.TripSection;
import com.tripquest.entity.User;
import com.tripquest.enums.DestinationCategory;
import com.tripquest.enums.TripStatus;
import com.tripquest.exception.BadRequestException;
import com.tripquest.exception.ResourceNotFoundException;
import com.tripquest.exception.UnauthorizedException;
import com.tripquest.mapper.TripMapper;
import com.tripquest.mapper.TripSectionMapper;
import com.tripquest.repository.DestinationRepository;
import com.tripquest.repository.TripRepository;
import com.tripquest.repository.TripSectionRepository;
import com.tripquest.repository.UserRepository;
import com.tripquest.service.ITripService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TripServiceImpl implements ITripService {

	private final TripRepository tripRepository;
	private final UserRepository userRepository;
	private final DestinationRepository destinationRepository;
	private final TripSectionRepository tripSectionRepository;
	private final TripMapper tripMapper;
	private final TripSectionMapper tripSectionMapper;

	
	@Override
	@Transactional
	public TripResponseDto createTrip(TripRequest request, String userEmail) {
		User user = findUserByEmail(userEmail);
		Destination destination = findDestinationById(request.getDestinationId());

		Trip trip = tripMapper.tripRequestToTrip(request);
		trip.setUser(user);
		trip.setDestination(destination);
		trip.setStatus(TripStatus.DRAFT);
		trip.setFeatured(false);
		
		if (request.getImageUrl() == null || request.getImageUrl().isBlank()) {
			trip.setImageUrl(destination.getImageUrl());
		} else {
			trip.setImageUrl(request.getImageUrl());
		}
		

		Set<TripSection> sections = mapTripSections(request.getSections(), trip);
		trip.setSections(sections);
		
		Trip savedTrip = tripRepository.save(trip);
		return tripMapper.tripToTripResponseDto(savedTrip);
	}

	@Override
	@Transactional
	public TripResponseDto updateTrip(Long tripId, TripRequest request, String userEmail) {
		User user = findUserByEmail(userEmail);
		Trip trip = findTripById(tripId);
		verifyTripOwner(trip, user);
		
		Destination destination = findDestinationById(request.getDestinationId());

		trip.setDestination(destination);
		trip.setCaption(request.getCaption());
		trip.setRating(request.getRating());
		trip.setStartDate(request.getStartDate());
		trip.setEndDate(request.getEndDate());
		
		if (request.getImageUrl() == null || request.getImageUrl().isBlank()) {
			trip.setImageUrl(destination.getImageUrl());
		} else {
			trip.setImageUrl(request.getImageUrl());
		}

		if (request.getStatus() != null) {
			trip.setStatus(request.getStatus());
		}

		updateTripSections(request.getSections(), trip);
		
		Trip updatedTrip = tripRepository.save(trip);
		return tripMapper.tripToTripResponseDto(updatedTrip);
	}

	@Override
	@Transactional
	public void deleteTrip(Long tripId, String userEmail) {
		User user = findUserByEmail(userEmail);
		Trip trip = findTripById(tripId);
		verifyTripOwner(trip, user);

		tripRepository.delete(trip);
	}

	@Override
	public TripResponseDto getMyTripById(Long tripId, String userEmail) {
		User user = findUserByEmail(userEmail);
		Trip trip = findTripById(tripId);
		verifyTripOwner(trip, user);
		
		return tripMapper.tripToTripResponseDto(trip);
	}

	@Override
	public List<TripResponseDto> getMyTrips(String userEmail, TripStatus status) {
		User user = findUserByEmail(userEmail);
		List<Trip> trips;
		
		if (status != null) {
			trips = tripRepository.findByUserAndStatus(user, status);
		} else {
			trips = tripRepository.findByUser(user);
		}
		
		return trips.stream()
				.map(tripMapper::tripToTripResponseDto) 
				.collect(Collectors.toList());
	}

	@Override
	@Transactional
	public void submitTripForApproval(Long tripId, String userEmail) {
		User user = findUserByEmail(userEmail);
		Trip trip = findTripById(tripId);
		verifyTripOwner(trip, user);
		
		if (trip.getStatus() != TripStatus.DRAFT) {
			throw new BadRequestException("Only trips in DRAFT status can be submitted for approval.");
		}
		
		trip.setStatus(TripStatus.PENDING_APPROVAL);
		tripRepository.save(trip);
	}

	private User findUserByEmail(String email) {
		return userRepository.findByEmail(email)
				.orElseThrow(() -> new ResourceNotFoundException("User", "email", email));
	}
	
	private Destination findDestinationById(Long id) {
		return destinationRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Destination", "id", id));
	}
	
	private Trip findTripById(Long id) {
		return tripRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Trip", "id", id));
	}
	
	private void verifyTripOwner(Trip trip, User user) {
		if (!trip.getUser().getId().equals(user.getId())) {
			throw new UnauthorizedException("You are not authorized to modify this trip.");
		}
	}
	
	private Set<TripSection> mapTripSections(Set<TripSectionDto> sectionDtos, Trip trip) {
		if (sectionDtos == null || sectionDtos.isEmpty()) {
			return new HashSet<>();
		}
		return sectionDtos.stream()
				.map(dto -> {
					TripSection section = tripSectionMapper.tripSectionDtoToTripSection(dto);
					section.setTrip(trip);
					return section;
				})
				.collect(Collectors.toSet());
	}
	
	private void updateTripSections(Set<TripSectionDto> sectionDtos, Trip trip) {
		trip.getSections().clear();

		if (sectionDtos != null) {
			Set<TripSection> newSections = sectionDtos.stream()
				.map(dto -> {
					TripSection section = tripSectionMapper.tripSectionDtoToTripSection(dto);
					section.setTrip(trip); 
					return section;
				})
				.collect(Collectors.toSet());
			
			trip.getSections().addAll(newSections);
		}
	}
	
}