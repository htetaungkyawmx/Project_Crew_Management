package com.gws.project_crew_management.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VesselRequest {

    @NotBlank(message = "Vessel name is required")
    private String vesselName;

    private String imoNumber;
    private String callSign;
    private String flagState;
    private String portOfRegistry;

    @Positive(message = "Gross tonnage must be positive")
    private BigDecimal grossTonnage;

    @Positive(message = "Net tonnage must be positive")
    private BigDecimal netTonnage;

    @Positive(message = "Dead weight must be positive")
    private BigDecimal deadWeight;

    @Positive(message = "Length must be positive")
    private BigDecimal length;

    @Positive(message = "Breadth must be positive")
    private BigDecimal breadth;

    @Positive(message = "Depth must be positive")
    private BigDecimal depth;

    @Positive(message = "Year built must be positive")
    private Integer yearBuilt;

    private String shipyard;
    private String owner;
    private String manager;
}