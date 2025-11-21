package com.tripquest.service;

import com.tripquest.dto.DestinationDto;
import com.tripquest.enums.DestinationCategory;
import java.util.List;

public interface IDestinationService {
	DestinationDto createDestination(DestinationDto dto);
	DestinationDto updateDestination(Long id, DestinationDto dto);
	void deleteDestination(Long id);
	DestinationDto getDestinationById(Long id);
	List<DestinationDto> getAllDestinations(DestinationCategory category);
}