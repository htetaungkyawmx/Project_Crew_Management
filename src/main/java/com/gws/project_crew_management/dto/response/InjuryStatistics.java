package com.gws.project_crew_management.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class InjuryStatistics {
    private long totalInjuries;
    private long underTreatment;
    private long recovered;
    private long workRelated;
    private long nonWorkRelated;
}