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
public class InjuryResponse {
    private String id;
    private String crewId;
    private String crewName;
    private LocalDate injuryDate;
    private String injuryType;
    private String injuryDetails;
    private String bodyPartAffected;
    private String severity;
    private String treatmentReceived;
    private String hospitalName;
    private String doctorName;
    private LocalDate recoveryDate;
    private boolean isWorkRelated;
    private LocalDate reportingDate;
    private String status; // Open, Recovered, Under Treatment
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}