package com.gws.project_crew_management.dto.response;

import com.gws.project_crew_management.enums.ContractStatus;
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
public class ContractResponse {
    private String id;
    private String crewId;
    private String crewName;
    private String vesselId;
    private String vesselName;
    private String contractNumber;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate signingDate;
    private String rankOnBoard;
    private BigDecimal salary;
    private String currency;
    private ContractStatus status;
    private boolean isActive;
    private String remarks;
    private Long daysRemaining;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}