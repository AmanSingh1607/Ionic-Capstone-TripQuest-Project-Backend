package com.tripquest.entity;

import java.util.Set;

import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import com.tripquest.enums.DestinationCategory;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter 
@Setter
@EqualsAndHashCode(callSuper = true, exclude = "trips")
@NoArgsConstructor
@AllArgsConstructor
@Entity
@SuperBuilder
@Table(name = "destinations")
@SQLDelete(sql = "UPDATE destinations SET is_deleted = true WHERE id = ?") 
@Where(clause = "is_deleted = false")
public class Destination extends BaseEntity {

	@Column(nullable = false)
	private String name;

	@Column(nullable = false)
	private String country;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private DestinationCategory category;

	@Lob
	@Column(columnDefinition = "TEXT")
	private String description;

	@Lob // Add this
	@Column(name = "image_url", columnDefinition = "TEXT")
	private String imageUrl;

	@OneToMany(mappedBy = "destination")
	private Set<Trip> trips;
}