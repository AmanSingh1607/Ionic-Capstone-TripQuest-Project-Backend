package com.tripquest.controller;

import java.security.Principal;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tripquest.dto.ProfileUpdateRequest;
import com.tripquest.dto.UserDto;
import com.tripquest.service.IProfileService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
public class ProfileController {

	private final IProfileService profileService;

	@PutMapping
	public ResponseEntity<UserDto> updateProfile(
			@RequestBody ProfileUpdateRequest request,
			Principal principal
	) {
		UserDto updatedUser = profileService.updateProfile(principal.getName(), request);
		return ResponseEntity.ok(updatedUser);
	}
}