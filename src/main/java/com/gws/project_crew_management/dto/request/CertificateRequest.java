package com.gws.project_crew_management.dto.request;

import com.gws.project_crew_management.enums.CertificateType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CertificateRequest {

    @NotBlank(message = "Crew ID is required")
    private String crewId;

    @NotBlank(message = "Certificate name is required")
    private String certificateName;

    @NotNull(message = "Certificate type is required")
    private CertificateType certificateType;

    private String licenseNumber;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private LocalDate trainingDate;
    private String issuingAuthority;
    private String remarks;
}