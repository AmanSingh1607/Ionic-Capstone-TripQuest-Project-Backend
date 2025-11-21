package com.tripquest.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tripquest.entity.TripSection;

public interface TripSectionRepository extends JpaRepository<TripSection, Long> {
	
	
}