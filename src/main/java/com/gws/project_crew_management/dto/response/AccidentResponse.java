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
public class AccidentResponse {
    private String id;
    private String crewId;
    private String crewName;
    private String vesselName;
    private String chineseVesselName;
    private LocalDate accidentDate;
    private String accidentType;
    private String accidentResult;
    private BigDecimal accidentCost;
    private String description;
    private String location;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}