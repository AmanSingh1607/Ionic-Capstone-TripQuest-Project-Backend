package com.tripquest.dto;

import lombok.Data;

@Data
public class TripCardDto {
	private Long id;
	private String userName;
	private String destinationImage;
	private Integer rating;
	private String caption;
	private boolean featured;
}