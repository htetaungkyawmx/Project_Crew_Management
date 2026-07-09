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
public class InjuryRequest {

    @NotBlank(message = "Crew ID is required")
    private String crewId;

    @NotNull(message = "Injury date is required")
    private LocalDate injuryDate;

    private String injuryType;

    @NotBlank(message = "Injury details are required")
    private String injuryDetails;

    private String bodyPartAffected;
    private String severity;
    private String treatmentReceived;
    private String hospitalName;
    private String doctorName;
    private LocalDate recoveryDate;
    private boolean isWorkRelated;
    private LocalDate reportingDate;
}