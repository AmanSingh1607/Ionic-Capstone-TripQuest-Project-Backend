package com.tripquest.mapper;

import com.tripquest.dto.TripSectionDto;
import com.tripquest.entity.TripSection;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TripSectionMapper {

	TripSectionDto tripSectionToTripSectionDto(TripSection tripSection);

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "deleted", ignore = true)
	@Mapping(target = "trip", ignore = true)
	TripSection tripSectionDtoToTripSection(TripSectionDto tripSectionDto);
}