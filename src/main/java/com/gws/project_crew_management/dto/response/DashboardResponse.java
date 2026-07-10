package com.gws.project_crew_management.dto.response;

import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@Builder
public class DashboardResponse {
    private DashboardStats stats;
    private List<CertificateExpiry> certificateExpiry;
    private List<ContractExpiry> contractExpiry;
    private List<RecentActivity> recentActivities;
    private List<UpcomingEvent> upcomingEvents;
    private List<OverdueCrew> overdueCrews;
    private List<EducationExpiry> educationExpiry;
    private PieChartData pieChart;

    @Data
    @Builder
    public static class DashboardStats {
        private long totalCrew;
        private long signOn;
        private long signOff;
        private long activeCrew;
        private long expiredCertificates;
        private long expiringSoon;
        private long activeContracts;
        private long contractsExpiringSoon;
        private long totalCertificates;
        private long totalContracts;
        private long totalPPT;
        private long totalVessels;
        private long activeVessels;
        private long inactiveVessels;
        private long totalPieChart;
    }

    @Data
    @Builder
    public static class CertificateExpiry {
        private String certificateName;
        private String crewName;
        private String expiryDate;
        private long daysRemaining;
        private String status;
    }

    @Data
    @Builder
    public static class ContractExpiry {
        private String contractNumber;
        private String vesselName;
        private String crewName;
        private String expiryDate;
        private long daysRemaining;
        private String status;
    }

    @Data
    @Builder
    public static class RecentActivity {
        private String activity;
        private String timestamp;
        private String user;
        private String type;
    }

    @Data
    @Builder
    public static class UpcomingEvent {
        private String title;
        private String date;
        private String type;
        private String description;
    }

    @Data
    @Builder
    public static class OverdueCrew {
        private String crewName;
        private String vesselName;
        private String rank;
        private long overdueDays;
        private String status;
    }

    @Data
    @Builder
    public static class EducationExpiry {
        private String crewName;
        private String vesselName;
        private String rank;
        private String educationName;
        private String expireDate;
        private String capacity;
        private String remainingDays;
    }

    @Data
    @Builder
    public static class PieChartData {
        private long totalCrew;
        private long signOn;
        private long signOff;
        private List<PieChartSegment> segments;
    }

    @Data
    @Builder
    public static class PieChartSegment {
        private String label;
        private long value;
        private String color;
    }
}