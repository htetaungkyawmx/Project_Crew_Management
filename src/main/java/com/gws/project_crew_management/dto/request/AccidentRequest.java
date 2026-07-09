package com.gws.project_crew_management.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class AccidentRequest {

    @NotBlank(message = "Crew ID is required")
    private String crewId;

    private String vesselName;
    private String chineseVesselName;

    @NotNull(message = "Accident date is required")
    private LocalDate accidentDate;

    private String accidentType;
    private String accidentResult;
    private BigDecimal accidentCost;
    private String description;
    private String location;
    private String status;
}