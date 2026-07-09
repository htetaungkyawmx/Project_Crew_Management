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
public class FamilyResponse {
    private String id;
    private String crewId;
    private String crewName;
    private String fullName;
    private String relation;
    private LocalDate dateOfBirth;
    private String phoneNumber;
    private String address;
    private String occupation;
    private boolean isEmergencyContact;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}