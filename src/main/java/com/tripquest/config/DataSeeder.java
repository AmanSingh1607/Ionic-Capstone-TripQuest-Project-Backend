package com.tripquest.config;

import java.util.Set;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.tripquest.entity.Destination;
import com.tripquest.entity.Role;
import com.tripquest.entity.User;
import com.tripquest.enums.DestinationCategory;
import com.tripquest.enums.RoleName;
import com.tripquest.repository.DestinationRepository;
import com.tripquest.repository.RoleRepository;
import com.tripquest.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

	private final RoleRepository roleRepo;
	private final UserRepository userRepo;
	private final PasswordEncoder encoder;
	private final DestinationRepository destinationRepo;

	@Override
	public void run(String... args) throws Exception {
		Role adminRole = roleRepo.findByName(RoleName.ROLE_ADMIN)
				.orElseGet(() -> roleRepo.save(new Role(RoleName.ROLE_ADMIN)));

		Role userRole = roleRepo.findByName(RoleName.ROLE_USER)
				.orElseGet(() -> roleRepo.save(new Role(RoleName.ROLE_USER)));

		if (!userRepo.existsByEmail("admin@gmail.com")) {
			User adminUser = User.builder()
					.name("Admin User")
					.email("admin@tripquest.com")
					.password(encoder.encode("admin123"))
					.roles(Set.of(adminRole))
					.isEnabled(true)
					.build();
			userRepo.save(adminUser);
		}

		if (!userRepo.existsByEmail("user@gmail.com")) {
			User regularUser = User.builder()
					.name("Regular User")
					.email("user@tripquest.com")
					.password(encoder.encode("user123"))
					.roles(Set.of(userRole))
					.isEnabled(true)
					.build();
			userRepo.save(regularUser);
		}
		
		if (destinationRepo.count() == 0) {
			destinationRepo.save(Destination.builder()
					.name("Goa")
					.country("India")
					.category(DestinationCategory.BEACH)
					.description("Famous for its beaches, nightlife, and tropical climate.")
					.imageUrl("https://media.cntraveller.in/wp-content/uploads/2016/10/arambol.jpg")
					.build());
					
			destinationRepo.save(Destination.builder()
					.name("Shimla")
					.country("India")
					.category(DestinationCategory.MOUNTAIN)
					.description("A popular hill station in northern India.")
					.imageUrl("https://s3.india.com/wp-content/uploads/2024/05/Feature-Image_-Shimla-2.jpg")
					.build());

			destinationRepo.save(Destination.builder()
					.name("Jaipur")
					.country("India")
					.category(DestinationCategory.HERITAGE)
					.description("The 'Pink City', known for its historic palaces and forts.")
					.imageUrl("https://cdn.britannica.com/25/242225-050-72142DF7/Front-facade-of-Palace-of-the-Winds-Hawa-Mahal-Jaipur-Rajasthan-India.jpg")
					.build());
					
			destinationRepo.save(Destination.builder()
					.name("Mumbai")
					.country("India")
					.category(DestinationCategory.CITY)
					.description("The financial capital of India, a bustling metropolis.")
					.imageUrl("https://cdn.britannica.com/26/84526-050-45452C37/Gateway-monument-India-entrance-Mumbai-Harbour-coast.jpg")
					.build());
		}
	}
}