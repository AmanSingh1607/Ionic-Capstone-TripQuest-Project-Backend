package com.tripquest.controller;

import com.tripquest.dto.TripResponseDto;
import com.tripquest.enums.TripStatus;
import com.tripquest.service.IAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

	private final IAdminService adminService;

	@GetMapping("/trips")
	public ResponseEntity<List<TripResponseDto>> getAllTrips(
			@RequestParam(required = false) TripStatus status
	) {
		List<TripResponseDto> trips = adminService.getAllTrips(status);
		return ResponseEntity.ok(trips);
	}

	@PostMapping("/trips/{id}/approve")
	public ResponseEntity<String> approveTrip(@PathVariable("id") Long id) {
		adminService.approveTrip(id);
		return ResponseEntity.ok("Trip approved successfully.");
	}

	@PostMapping("/trips/{id}/reject")
	public ResponseEntity<String> rejectTrip(@PathVariable("id") Long id) {
		adminService.rejectTrip(id);
		return ResponseEntity.ok("Trip rejected successfully.");
	}

	@PostMapping("/trips/{id}/feature")
	public ResponseEntity<String> featureTrip(
			@PathVariable("id") Long id,
			@RequestBody Map<String, Boolean> payload
	) {
		boolean feature = payload.getOrDefault("feature", false);
		adminService.featureTrip(id, feature);
		String message = feature ? "Trip featured successfully." : "Trip unfeatured successfully.";
		return ResponseEntity.ok(message);
	}
}