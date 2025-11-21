package com.tripquest.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.tripquest.entity.Destination;
import com.tripquest.entity.Trip;
import com.tripquest.entity.User;
import com.tripquest.enums.TripStatus;

public interface TripRepository extends JpaRepository<Trip, Long> {

	@Query("SELECT t FROM Trip t JOIN FETCH t.destination JOIN FETCH t.user WHERE t.user = :user")
	List<Trip> findByUser(User user);

	@Query("SELECT t FROM Trip t JOIN FETCH t.destination JOIN FETCH t.user WHERE t.user = :user AND t.status = :status")
	List<Trip> findByUserAndStatus(User user, TripStatus status);

	@Query("SELECT t FROM Trip t JOIN FETCH t.destination JOIN FETCH t.user WHERE t.status = :status")
	List<Trip> findByStatus(TripStatus status);

	@Query("SELECT t FROM Trip t JOIN FETCH t.destination JOIN FETCH t.user")
	@Override
	List<Trip> findAll();

	List<Trip> findByStatusAndFeatured(TripStatus status, boolean featured);
	
	long countByDestination(Destination destination);
}