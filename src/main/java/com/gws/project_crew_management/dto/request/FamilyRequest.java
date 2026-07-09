package com.gws.project_crew_management.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FamilyRequest {

    @NotBlank(message = "Crew ID is required")
    private String crewId;

    @NotBlank(message = "Full name is required")
    private String fullName;

    @NotBlank(message = "Relation is required")
    private String relation;

    private LocalDate dateOfBirth;
    private String phoneNumber;
    private String address;
    private String occupation;
    private boolean isEmergencyContact;
}