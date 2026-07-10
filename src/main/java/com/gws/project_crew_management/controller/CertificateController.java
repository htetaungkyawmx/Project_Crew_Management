package com.gws.project_crew_management.controller;

import com.gws.project_crew_management.dto.request.CertificateRequest;
import com.gws.project_crew_management.dto.response.CertificateResponse;
import com.gws.project_crew_management.dto.response.ApiResponse;
import com.gws.project_crew_management.dto.response.CertificateStatistics;
import com.gws.project_crew_management.service.CertificateService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/certificates")
@RequiredArgsConstructor
public class CertificateController {

    private final CertificateService certificateService;

    @GetMapping
    public ResponseEntity<Page<CertificateResponse>> getAllCertificates(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String crewId,
            @RequestParam(required = false) String certificateType,
            @RequestParam(required = false) Boolean isExpiring,
            Pageable pageable) {
        return ResponseEntity.ok(certificateService.getAllCertificates(search, crewId, certificateType, isExpiring, pageable));
    }

    @GetMapping("/crew/{crewId}")
    public ResponseEntity<Page<CertificateResponse>> getCertificatesByCrew(
            @PathVariable String crewId,
            Pageable pageable) {
        return ResponseEntity.ok(certificateService.getCertificatesByCrew(crewId, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CertificateResponse> getCertificateById(@PathVariable String id) {
        return ResponseEntity.ok(certificateService.getCertificateById(id));
    }

    @PostMapping
    public ResponseEntity<CertificateResponse> createCertificate(@Valid @RequestBody CertificateRequest certificateRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(certificateService.createCertificate(certificateRequest));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CertificateResponse> updateCertificate(@PathVariable String id, @Valid @RequestBody CertificateRequest certificateRequest) {
        return ResponseEntity.ok(certificateService.updateCertificate(id, certificateRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCertificate(@PathVariable String id) {
        certificateService.deleteCertificate(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/file")
    public ResponseEntity<String> uploadCertificateFile(
            @PathVariable String id,
            @RequestParam("file") MultipartFile file) {
        return ResponseEntity.ok(certificateService.uploadCertificateFile(id, file));
    }

    @GetMapping("/expiring")
    public ResponseEntity<Page<CertificateResponse>> getExpiringCertificates(
            @RequestParam(defaultValue = "30") int days,
            Pageable pageable) {
        return ResponseEntity.ok(certificateService.getExpiringCertificates(days, pageable));
    }

    @GetMapping("/expired")
    public ResponseEntity<Page<CertificateResponse>> getExpiredCertificates(Pageable pageable) {
        return ResponseEntity.ok(certificateService.getExpiredCertificates(pageable));
    }

    @GetMapping("/statistics")
    public ResponseEntity<CertificateStatistics> getCertificateStatistics() {
        return ResponseEntity.ok(certificateService.getCertificateStatistics());
    }
}