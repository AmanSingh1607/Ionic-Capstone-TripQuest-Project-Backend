package com.tripquest.entity;

import java.time.LocalDate;
import java.util.Set;

import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import com.tripquest.enums.TripStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter
@EqualsAndHashCode(callSuper = true, exclude = {"user", "destination", "sections"})
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "trips")
@SQLDelete(sql = "UPDATE trips SET is_deleted = true WHERE id = ?") 
@Where(clause = "is_deleted = false")
public class Trip extends BaseEntity {

	@Lob
	@Column(columnDefinition = "TEXT")
	private String caption;

	private Integer rating;

	@Lob 
	@Column(name = "image_url", columnDefinition = "TEXT")
	private String imageUrl;

	@Column(name = "start_date")
	private LocalDate startDate;

	@Column(name = "end_date")
	private LocalDate endDate;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private TripStatus status;

	@Column(name = "is_featured", nullable = false)
	private boolean featured = false;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "destination_id", nullable = false)
	private Destination destination;

	@OneToMany(mappedBy = "trip", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
	private Set<TripSection> sections;
}