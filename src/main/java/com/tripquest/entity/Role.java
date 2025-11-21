package com.tripquest.entity;

import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import com.tripquest.enums.RoleName;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "roles")
@SQLDelete(sql = "UPDATE roles SET is_deleted = true WHERE id = ?") 
@Where(clause = "is_deleted = false")
public class Role extends BaseEntity {

	@Enumerated(EnumType.STRING)
	@Column(length = 20, unique = true, nullable = false)
	private RoleName name;
}