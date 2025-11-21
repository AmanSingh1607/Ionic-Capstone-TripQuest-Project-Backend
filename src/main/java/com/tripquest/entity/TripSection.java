package com.tripquest.entity;

import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter
@EqualsAndHashCode(callSuper = true, exclude = "trip")
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "trip_sections")
@SQLDelete(sql = "UPDATE trip_sections SET is_deleted = true WHERE id = ?") 
@Where(clause = "is_deleted = false")
public class TripSection extends BaseEntity {

	@Column(nullable = false)
	private String title;

	@Lob
	@Column(columnDefinition = "TEXT", nullable = false)
	private String content;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "trip_id", nullable = false)
	private Trip trip;
}