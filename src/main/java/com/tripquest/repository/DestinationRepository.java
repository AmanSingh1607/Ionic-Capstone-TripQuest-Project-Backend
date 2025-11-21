package com.tripquest.repository;

import com.tripquest.entity.Destination;
import com.tripquest.enums.DestinationCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DestinationRepository extends JpaRepository<Destination, Long> {

	List<Destination> findByCategory(DestinationCategory category);
	
}