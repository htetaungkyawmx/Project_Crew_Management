package com.gws.project_crew_management.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CertificateStatistics {
    private long totalCertificates;
    private long validCertificates;
    private long expiringSoon;
    private long expiredCertificates;
}