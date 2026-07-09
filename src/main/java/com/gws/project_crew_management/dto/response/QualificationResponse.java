package com.gws.project_crew_management.dto.response;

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
public class QualificationResponse {
    private String id;
    private String crewId;
    private String crewName;
    private String qualificationName;
    private String institution;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private String fileUrl;
    private String remarks;
    private boolean isActive;
    private Long daysRemaining;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}