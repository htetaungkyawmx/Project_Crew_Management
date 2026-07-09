package com.gws.project_crew_management.dto.response;

import com.gws.project_crew_management.enums.CertificateType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CertificateResponse {
    private String id;
    private String crewId;
    private String crewName;
    private String certificateName;
    private CertificateType certificateType;
    private String licenseNumber;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private LocalDate trainingDate;
    private String issuingAuthority;
    private String fileUrl;
    private String remarks;
    private boolean isActive;
    private Long daysRemaining; // Computed field
    private String status; // Valid, Expiring, Expired
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}