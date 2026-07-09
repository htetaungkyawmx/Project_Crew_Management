package com.gws.project_crew_management.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ContractStatistics {
    private long totalContracts;
    private long activeContracts;
    private long completedContracts;
    private long expiringSoon;
    private long expiredContracts;
}