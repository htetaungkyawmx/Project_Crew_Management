package com.gws.project_crew_management.service.impl;

import com.gws.project_crew_management.dto.request.CertificateRequest;
import com.gws.project_crew_management.dto.response.CertificateResponse;
import com.gws.project_crew_management.dto.response.CertificateStatistics;
import com.gws.project_crew_management.entity.Certificate;
import com.gws.project_crew_management.entity.Crew;
import com.gws.project_crew_management.exception.ResourceNotFoundException;
import com.gws.project_crew_management.mapper.CertificateMapper;
import com.gws.project_crew_management.repository.CertificateRepository;
import com.gws.project_crew_management.repository.CrewRepository;
import com.gws.project_crew_management.service.CertificateService;
import com.gws.project_crew_management.util.FileUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class CertificateServiceImpl implements CertificateService {

    private final CertificateRepository certificateRepository;
    private final CrewRepository crewRepository;
    private final CertificateMapper certificateMapper;
    private final FileUtils fileUtils;

    @Override
    @Transactional
    public CertificateResponse createCertificate(CertificateRequest request) {
        Crew crew = crewRepository.findById(request.getCrewId())
                .orElseThrow(() -> new ResourceNotFoundException("Crew not found with ID: " + request.getCrewId()));

        Certificate certificate = certificateMapper.toEntity(request);
        certificate.setCrew(crew);
        certificate.setCreatedAt(LocalDateTime.now());
        certificate.setUpdatedAt(LocalDateTime.now());
        certificate.setActive(true);

        Certificate savedCertificate = certificateRepository.save(certificate);
        log.info("Certificate created successfully with ID: {}", savedCertificate.getId());
        return certificateMapper.toResponse(savedCertificate);
    }

    @Override
    @Transactional
    public CertificateResponse updateCertificate(String id, CertificateRequest request) {
        Certificate existing = certificateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Certificate not found with ID: " + id));

        if (!existing.getCrew().getId().equals(request.getCrewId())) {
            Crew newCrew = crewRepository.findById(request.getCrewId())
                    .orElseThrow(() -> new ResourceNotFoundException("Crew not found with ID: " + request.getCrewId()));
            existing.setCrew(newCrew);
        }

        certificateMapper.updateEntity(request, existing);
        existing.setUpdatedAt(LocalDateTime.now());

        Certificate updated = certificateRepository.save(existing);
        log.info("Certificate updated successfully with ID: {}", updated.getId());
        return certificateMapper.toResponse(updated);
    }

    @Override
    @Transactional
    public void deleteCertificate(String id) {
        Certificate certificate = certificateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Certificate not found with ID: " + id));
        certificate.setActive(false);
        certificateRepository.save(certificate);
        log.info("Certificate deactivated successfully with ID: {}", id);
    }

    @Override
    public CertificateResponse getCertificateById(String id) {
        Certificate certificate = certificateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Certificate not found with ID: " + id));
        return certificateMapper.toResponse(certificate);
    }

    @Override
    public Page<CertificateResponse> getAllCertificates(String search, String crewId, String certificateType, Boolean isExpiring, Pageable pageable) {
        Page<Certificate> certificates;

        if (search != null && !search.isEmpty()) {
            certificates = certificateRepository.searchCertificates(search, pageable);
        } else if (crewId != null && !crewId.isEmpty()) {
            certificates = certificateRepository.findByCrewId(crewId, pageable);
        } else if (certificateType != null && !certificateType.isEmpty()) {
            certificates = certificateRepository.findByCertificateType(certificateType, pageable);
        } else if (isExpiring != null && isExpiring) {
            LocalDate today = LocalDate.now();
            LocalDate thirtyDaysLater = today.plusDays(30);
            certificates = certificateRepository.findByExpiryDateBetween(today, thirtyDaysLater, pageable);
        } else {
            certificates = certificateRepository.findAll(pageable);
        }

        return certificates.map(certificateMapper::toResponse);
    }

    @Override
    public Page<CertificateResponse> getCertificatesByCrew(String crewId, Pageable pageable) {
        return certificateRepository.findByCrewId(crewId, pageable)
                .map(certificateMapper::toResponse);
    }

    @Override
    @Transactional
    public String uploadCertificateFile(String certificateId, MultipartFile file) {
        Certificate certificate = certificateRepository.findById(certificateId)
                .orElseThrow(() -> new ResourceNotFoundException("Certificate not found with ID: " + certificateId));

        String fileName = fileUtils.saveFile(file, "certificates/" + certificateId);
        certificate.setFileUrl(fileName);
        certificateRepository.save(certificate);

        return fileName;
    }

    @Override
    public Page<CertificateResponse> getExpiringCertificates(int days, Pageable pageable) {
        LocalDate today = LocalDate.now();
        LocalDate futureDate = today.plusDays(days);
        return certificateRepository.findByExpiryDateBetween(today, futureDate, pageable)
                .map(certificateMapper::toResponse);
    }

    @Override
    public Page<CertificateResponse> getExpiredCertificates(Pageable pageable) {
        LocalDate today = LocalDate.now();
        return certificateRepository.findByExpiryDateBefore(today, pageable)
                .map(certificateMapper::toResponse);
    }

    @Override
    public CertificateStatistics getCertificateStatistics() {
        LocalDate today = LocalDate.now();
        long total = certificateRepository.count();
        long expired = certificateRepository.countByExpiryDateBefore(today);
        long expiringSoon = certificateRepository.countByExpiryDateBetween(today, today.plusDays(30));
        long valid = total - expired - expiringSoon;

        return CertificateStatistics.builder()
                .totalCertificates(total)
                .validCertificates(valid)
                .expiringSoon(expiringSoon)
                .expiredCertificates(expired)
                .build();
    }
}