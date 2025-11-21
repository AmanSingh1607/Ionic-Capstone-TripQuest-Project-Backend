package com.tripquest.service.impl;

import com.tripquest.dto.ProfileUpdateRequest;
import com.tripquest.dto.UserDto;
import com.tripquest.entity.User;
import com.tripquest.exception.ResourceNotFoundException;
import com.tripquest.mapper.UserMapper;
import com.tripquest.repository.UserRepository;
import com.tripquest.service.IProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProfileServiceImpl implements IProfileService {

	private final UserRepository userRepository;
	private final UserMapper userMapper;

	@Override
	public UserDto updateProfile(String userEmail, ProfileUpdateRequest request) {
		User user = userRepository.findByEmail(userEmail)
				.orElseThrow(() -> new ResourceNotFoundException("User", "email", userEmail));
		
		user.setName(request.getName());
		User updatedUser = userRepository.save(user);
		
		return userMapper.userToUserDto(updatedUser);
	}
}