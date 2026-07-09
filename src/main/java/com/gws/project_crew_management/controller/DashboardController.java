package com.gws.project_crew_management.controller;

import com.gws.project_crew_management.dto.response.DashboardResponse;
import com.gws.project_crew_management.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/stats")
    public ResponseEntity<DashboardResponse> getDashboardStats() {
        return ResponseEntity.ok(dashboardService.getDashboardStats());
    }

    @GetMapping("/certificates/expiring")
    public ResponseEntity<DashboardResponse.CertificateExpiry> getExpiringCertificates() {
        return ResponseEntity.ok(dashboardService.getExpiringCertificates());
    }

    @GetMapping("/contracts/expiring")
    public ResponseEntity<DashboardResponse.ContractExpiry> getExpiringContracts() {
        return ResponseEntity.ok(dashboardService.getExpiringContracts());
    }

    @GetMapping("/recent-activities")
    public ResponseEntity<DashboardResponse.RecentActivity> getRecentActivities() {
        return ResponseEntity.ok(dashboardService.getRecentActivities());
    }
}