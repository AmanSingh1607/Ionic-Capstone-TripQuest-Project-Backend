package com.tripquest.service.impl;

import com.tripquest.dto.AdminDashboardDto;
import com.tripquest.dto.UserDashboardDto;
import com.tripquest.entity.Trip;
import com.tripquest.entity.User;
import com.tripquest.enums.TripStatus;
import com.tripquest.exception.ResourceNotFoundException;
import com.tripquest.repository.TripRepository;
import com.tripquest.repository.UserRepository;
import com.tripquest.service.IDashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements IDashboardService {

	private final UserRepository userRepository;
	private final TripRepository tripRepository;

	@Override
	public UserDashboardDto getUserDashboard(String userEmail) {
		User user = userRepository.findByEmail(userEmail)
				.orElseThrow(() -> new ResourceNotFoundException("User", "email", userEmail));

		List<Trip> userTrips = tripRepository.findByUser(user);

		long totalTrips = userTrips.size();
		long featuredTripsCount = userTrips.stream().filter(Trip::isFeatured).count();

		Map<String, Long> tripsByCategory = userTrips.stream()
				.collect(Collectors.groupingBy(
						trip -> trip.getDestination().getCategory().name(),
						Collectors.counting()
				));

		return UserDashboardDto.builder()
				.totalTrips(totalTrips)
				.featuredTripsCount(featuredTripsCount)
				.tripsByCategory(tripsByCategory)
				.build();
	} 

	@Override
	public AdminDashboardDto getAdminDashboard() {
		long totalUsers = userRepository.count();
		List<Trip> allTrips = tripRepository.findAll();

		long totalTrips = allTrips.size();
		long pendingTrips = allTrips.stream().filter(t -> t.getStatus() == TripStatus.PENDING_APPROVAL).count();
		long approvedTrips = allTrips.stream().filter(t -> t.getStatus() == TripStatus.APPROVED).count();
		long rejectedTrips = allTrips.stream().filter(t -> t.getStatus() == TripStatus.REJECTED).count(); // <-- FIX #2: THIS SEMICOLON WAS MISSING

		Map<String, Long> tripsByCategory = allTrips.stream()
				.collect(Collectors.groupingBy(
						trip -> trip.getDestination().getCategory().name(),
						Collectors.counting()
				));

		return AdminDashboardDto.builder()
				.totalUsers(totalUsers)
				.totalTrips(totalTrips)
				.pendingTrips(pendingTrips)
				.approvedTrips(approvedTrips)
				.rejectedTrips(rejectedTrips)
				.tripsByCategory(tripsByCategory)
				.build();
	}
}