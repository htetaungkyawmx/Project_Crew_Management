package com.gws.project_crew_management.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VesselResponse {
    private String id;
    private String vesselName;
    private String imoNumber;
    private String callSign;
    private String flagState;
    private String portOfRegistry;
    private BigDecimal grossTonnage;
    private BigDecimal netTonnage;
    private BigDecimal deadWeight;
    private BigDecimal length;
    private BigDecimal breadth;
    private BigDecimal depth;
    private Integer yearBuilt;
    private String shipyard;
    private String owner;
    private String manager;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}