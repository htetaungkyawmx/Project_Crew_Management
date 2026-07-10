package com.gws.project_crew_management.service;

import com.gws.project_crew_management.dto.request.CertificateRequest;
import com.gws.project_crew_management.dto.response.CertificateResponse;
import com.gws.project_crew_management.dto.response.CertificateStatistics;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

public interface CertificateService {

    CertificateResponse createCertificate(CertificateRequest request);
    CertificateResponse updateCertificate(String id, CertificateRequest request);
    void deleteCertificate(String id);
    CertificateResponse getCertificateById(String id);

    Page<CertificateResponse> getAllCertificates(String search, String crewId, String certificateType, Boolean isExpiring, Pageable pageable);
    Page<CertificateResponse> getCertificatesByCrew(String crewId, Pageable pageable);
    String uploadCertificateFile(String certificateId, MultipartFile file);
    Page<CertificateResponse> getExpiringCertificates(int days, Pageable pageable);
    Page<CertificateResponse> getExpiredCertificates(Pageable pageable);
    CertificateStatistics getCertificateStatistics();
}