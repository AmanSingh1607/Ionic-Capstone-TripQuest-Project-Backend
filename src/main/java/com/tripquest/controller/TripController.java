package com.tripquest.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tripquest.dto.TripRequest;
import com.tripquest.dto.TripResponseDto;
import com.tripquest.enums.TripStatus;
import com.tripquest.service.ITripService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/trips")
@RequiredArgsConstructor
public class TripController {

	private final ITripService tripService;

	@PostMapping
	public ResponseEntity<TripResponseDto> createTrip(
			@RequestBody TripRequest tripRequest,
			Principal principal
	) {
		TripResponseDto createdTrip = tripService.createTrip(tripRequest, principal.getName());
		return new ResponseEntity<>(createdTrip, HttpStatus.CREATED);
	}

	@PutMapping("/{id}")
	public ResponseEntity<TripResponseDto> updateTrip(
			@PathVariable("id") Long id,
			@RequestBody TripRequest tripRequest,
			Principal principal
	) {
		TripResponseDto updatedTrip = tripService.updateTrip(id, tripRequest, principal.getName());
		return ResponseEntity.ok(updatedTrip);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteTrip(
			@PathVariable("id") Long id,
			Principal principal
	) {
		tripService.deleteTrip(id, principal.getName());
		return ResponseEntity.ok("Trip deleted successfully.");
	}

	@GetMapping("/{id}")
	public ResponseEntity<TripResponseDto> getMyTripById(
			@PathVariable("id") Long id,
			Principal principal
	) {
		TripResponseDto trip = tripService.getMyTripById(id, principal.getName());
		return ResponseEntity.ok(trip);
	}

	@GetMapping
	public ResponseEntity<List<TripResponseDto>> getMyTrips(
			@RequestParam(required = false) TripStatus status,
			Principal principal
	) {
		List<TripResponseDto> trips = tripService.getMyTrips(principal.getName(), status);
		return ResponseEntity.ok(trips);
	}

	@PostMapping("/{id}/submit") 
	public ResponseEntity<String> submitTripForApproval(
			@PathVariable("id") Long id,
			Principal principal
	) {
		tripService.submitTripForApproval(id, principal.getName());
		return ResponseEntity.ok("Trip submitted for approval.");
	}
} 