package com.tripquest.service.impl;

import com.tripquest.dto.AuthRequest;
import com.tripquest.dto.AuthResponse;
import com.tripquest.dto.RegisterRequest;
import com.tripquest.entity.Role;
import com.tripquest.entity.User;
import com.tripquest.enums.RoleName;
import com.tripquest.exception.BadRequestException;
import com.tripquest.exception.ResourceNotFoundException;
import com.tripquest.mapper.UserMapper;
import com.tripquest.repository.RoleRepository;
import com.tripquest.repository.UserRepository;
import com.tripquest.security.JwtTokenProvider;
import com.tripquest.service.IAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements IAuthService {

	private final AuthenticationManager authenticationManager;
	private final UserRepository userRepository;
	private final RoleRepository roleRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtTokenProvider jwtTokenProvider;
	private final UserMapper userMapper;

	@Override
	public AuthResponse register(RegisterRequest request) {
		if (userRepository.existsByEmail(request.getEmail())) {
			throw new BadRequestException("Email address already in use.");
		}

		User user = userMapper.registerRequestToUser(request);
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setEnabled(true); 

		Role userRole = roleRepository.findByName(RoleName.ROLE_USER)
				.orElseThrow(() -> new ResourceNotFoundException("Role", "name", RoleName.ROLE_USER));
		user.setRoles(Set.of(userRole));

		User savedUser = userRepository.save(user);

		Authentication authentication = new UsernamePasswordAuthenticationToken(
				savedUser.getEmail(), request.getPassword()
		);
		
		SecurityContextHolder.getContext().setAuthentication(authentication);
		String token = jwtTokenProvider.generateToken(authentication);

		return AuthResponse.builder()
				.token(token)
				.name(savedUser.getName())
				.email(savedUser.getEmail())
				.roles(savedUser.getRoles().stream()
						.map(role -> role.getName().name())
						.collect(Collectors.toSet()))
				.build();
	}

	@Override
	public AuthResponse login(AuthRequest request) {
		Authentication authentication = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(
						request.getEmail(),
						request.getPassword()
				)
		);

		SecurityContextHolder.getContext().setAuthentication(authentication);
		String token = jwtTokenProvider.generateToken(authentication);

		User user = userRepository.findByEmail(request.getEmail())
				.orElseThrow(() -> new ResourceNotFoundException("User", "email", request.getEmail()));

		return AuthResponse.builder()
				.token(token)
				.name(user.getName())
				.email(user.getEmail())
				.roles(user.getRoles().stream()
						.map(role -> role.getName().name())
						.collect(Collectors.toSet()))
				.build();
	}
}