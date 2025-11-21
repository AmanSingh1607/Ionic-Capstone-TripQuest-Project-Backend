package com.tripquest.controller;

import com.tripquest.dto.DestinationDto;
import com.tripquest.enums.DestinationCategory;
import com.tripquest.service.IDestinationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/destinations")
@RequiredArgsConstructor
public class DestinationController {

	private final IDestinationService destinationService;

	@PostMapping
	public ResponseEntity<DestinationDto> createDestination(@RequestBody DestinationDto destinationDto) {
		DestinationDto savedDestination = destinationService.createDestination(destinationDto);
		return new ResponseEntity<>(savedDestination, HttpStatus.CREATED);
	}

	@PutMapping("/{id}")
	public ResponseEntity<DestinationDto> updateDestination(
			@PathVariable("id") Long id,
			@RequestBody DestinationDto destinationDto
	) {
		DestinationDto updatedDestination = destinationService.updateDestination(id, destinationDto);
		return ResponseEntity.ok(updatedDestination);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteDestination(@PathVariable("id") Long id) {
		destinationService.deleteDestination(id);
		return ResponseEntity.ok("Destination deleted successfully.");
	}

	@GetMapping("/{id}")
	public ResponseEntity<DestinationDto> getDestinationById(@PathVariable("id") Long id) {
		return ResponseEntity.ok(destinationService.getDestinationById(id));
	}

	@GetMapping
	public ResponseEntity<List<DestinationDto>> getAllDestinations(
			@RequestParam(required = false) DestinationCategory category
	) {
		List<DestinationDto> destinations = destinationService.getAllDestinations(category);
		return ResponseEntity.ok(destinations);
	}
}