package com.tripquest.dto;

import java.util.Set;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthResponse {
	private String token;
	private String name;
	private String email;
	private Set<String> roles;
}