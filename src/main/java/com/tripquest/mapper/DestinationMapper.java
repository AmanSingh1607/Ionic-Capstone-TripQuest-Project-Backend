package com.tripquest.mapper;

import com.tripquest.dto.DestinationDto;
import com.tripquest.entity.Destination;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring") // This line is the critical fix
public interface DestinationMapper {

	DestinationDto destinationToDestinationDto(Destination destination);

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "isDeleted", ignore = true) // Use isDeleted, not deleted
	@Mapping(target = "trips", ignore = true)
	Destination destinationDtoToDestination(DestinationDto destinationDto);
}