package com.tripquest.mapper;

import com.tripquest.dto.TripCardDto;
import com.tripquest.dto.TripRequest;
import com.tripquest.dto.TripResponseDto;
import com.tripquest.entity.Trip;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {UserMapper.class, DestinationMapper.class, TripSectionMapper.class})
public interface TripMapper {

	@Mapping(target = "userName", source = "user.name")
	@Mapping(target = "destinationImage", source = "imageUrl")
	TripCardDto tripToTripCardDto(Trip trip);

	@Mapping(target = "user", source = "user")
	@Mapping(target = "destination", source = "destination")
	TripResponseDto tripToTripResponseDto(Trip trip);

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "deleted", ignore = true)
	@Mapping(target = "user", ignore = true)
	@Mapping(target = "destination", ignore = true)
	@Mapping(target = "featured", ignore = true)
	Trip tripRequestToTrip(TripRequest tripRequest);
}