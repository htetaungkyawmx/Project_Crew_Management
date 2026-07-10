package com.gws.project_crew_management.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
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
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}