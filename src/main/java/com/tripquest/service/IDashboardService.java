package com.tripquest.service;

import com.tripquest.dto.AdminDashboardDto;
import com.tripquest.dto.UserDashboardDto;

public interface IDashboardService {
	UserDashboardDto getUserDashboard(String userEmail);
	AdminDashboardDto getAdminDashboard();
}