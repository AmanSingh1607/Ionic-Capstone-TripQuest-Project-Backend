package com.tripquest.controller;

import java.security.Principal;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tripquest.dto.AdminDashboardDto;
import com.tripquest.dto.UserDashboardDto;
import com.tripquest.service.IDashboardService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

	private final IDashboardService dashboardService;

	@GetMapping("/user")
	public ResponseEntity<UserDashboardDto> getUserDashboard(Principal principal) {
		UserDashboardDto dashboardDto = dashboardService.getUserDashboard(principal.getName());
		return ResponseEntity.ok(dashboardDto);
	}

	@GetMapping("/admin")
	public ResponseEntity<AdminDashboardDto> getAdminDashboard() {
		AdminDashboardDto dashboardDto = dashboardService.getAdminDashboard();
		return ResponseEntity.ok(dashboardDto);
	}
}