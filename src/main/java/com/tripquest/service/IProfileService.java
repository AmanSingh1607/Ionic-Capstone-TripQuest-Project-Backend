package com.tripquest.service;

import com.tripquest.dto.ProfileUpdateRequest;
import com.tripquest.dto.UserDto;

public interface IProfileService {
	UserDto updateProfile(String userEmail, ProfileUpdateRequest request);
}