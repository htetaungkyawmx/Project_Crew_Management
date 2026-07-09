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

    @Data
    @Builder
    public static class DashboardStats {
        private long totalCrew;
        private long activeCrew;
        private long expiredCertificates;
        private long expiringSoon;
        private long activeContracts;
        private long contractsExpiringSoon;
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
}