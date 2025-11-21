package com.tripquest.dto;

import com.tripquest.enums.DestinationCategory;
import lombok.Data;

@Data
public class DestinationDto {
	private Long id;
	private String name;
	private String country;
	private DestinationCategory category;
	private String description;
	private String imageUrl;
}