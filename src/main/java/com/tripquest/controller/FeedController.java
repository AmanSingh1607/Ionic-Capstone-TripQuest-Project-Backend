package com.tripquest.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tripquest.dto.TripCardDto;
import com.tripquest.dto.TripResponseDto;
import com.tripquest.service.IFeedService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/feed")
@RequiredArgsConstructor
public class FeedController {

	private final IFeedService feedService;

	@GetMapping
	public ResponseEntity<List<TripCardDto>> getPublicFeed() {
		List<TripCardDto> feed = feedService.getPublicFeed();
		return ResponseEntity.ok(feed);
	}

	@GetMapping("/{id}")
	public ResponseEntity<TripResponseDto> getPublicTripDetails(@PathVariable("id") Long id) {
		TripResponseDto trip = feedService.getPublicTripDetails(id);
		return ResponseEntity.ok(trip);
	}
}