package com.gws.project_crew_management.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InjuryRequest {

    @NotBlank(message = "Crew ID is required")
    private String crewId;

    private String illness;
    private String medicalName;
    private String hospital;
    private LocalDate treatmentStartDate;
    private LocalDate recoveryDate;
    private String publicPrivate;
    private BigDecimal expenseWon;
    private BigDecimal expenseEx;
    private String remarks;
    private String injuryType;
    private String injuryDetails;
    private String bodyPartAffected;
    private String severity;
    private String treatmentReceived;
    private String doctorName;
    private boolean isWorkRelated;
    private LocalDate reportingDate;
}