package com.tripquest.service;

import com.tripquest.dto.AuthRequest;
import com.tripquest.dto.AuthResponse;
import com.tripquest.dto.RegisterRequest;

public interface IAuthService {
	AuthResponse register(RegisterRequest request);
	AuthResponse login(AuthRequest request);
}