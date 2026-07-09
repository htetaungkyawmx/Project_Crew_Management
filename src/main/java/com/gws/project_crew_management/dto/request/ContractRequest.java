package com.gws.project_crew_management.dto.request;

import com.gws.project_crew_management.enums.ContractStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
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
public class ContractRequest {

    @NotBlank(message = "Crew ID is required")
    private String crewId;

    @NotBlank(message = "Vessel ID is required")
    private String vesselId;

    private String contractNumber;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    @NotNull(message = "End date is required")
    private LocalDate endDate;

    private LocalDate signingDate;
    private String rankOnBoard;

    @Positive(message = "Salary must be positive")
    private BigDecimal salary;

    private String currency;

    @NotNull(message = "Status is required")
    private ContractStatus status;

    private String remarks;
}