package com.gws.project_crew_management.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QualificationRequest {

    @NotBlank(message = "Crew ID is required")
    private String crewId;

    @NotBlank(message = "Qualification name is required")
    private String qualificationName;

    private String institution;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private String remarks;
}