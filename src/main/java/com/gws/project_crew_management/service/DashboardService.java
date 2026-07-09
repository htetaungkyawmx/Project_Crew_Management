package com.gws.project_crew_management.service;

import com.gws.project_crew_management.dto.response.DashboardResponse;

public interface DashboardService {
    DashboardResponse getDashboardStats();
    DashboardResponse.CertificateExpiry getExpiringCertificates();
    DashboardResponse.ContractExpiry getExpiringContracts();
    DashboardResponse.RecentActivity getRecentActivities();
}