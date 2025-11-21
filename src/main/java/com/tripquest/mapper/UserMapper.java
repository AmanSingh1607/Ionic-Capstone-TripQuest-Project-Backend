package com.tripquest.mapper;

import com.tripquest.dto.RegisterRequest;
import com.tripquest.dto.UserDto;
import com.tripquest.entity.Role;
import com.tripquest.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UserMapper {

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "isDeleted", ignore = true) 
	@Mapping(target = "isEnabled", ignore = true) 
	@Mapping(target = "roles", ignore = true)
	User registerRequestToUser(RegisterRequest registerRequest);

	UserDto userToUserDto(User user);

	default Set<String> mapRoles(Set<Role> roles) {
		if (roles == null) {
			return null;
		}
		return roles.stream()
				.map(role -> role.getName().name())
				.collect(Collectors.toSet());
	}
}