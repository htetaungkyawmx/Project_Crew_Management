package com.gws.project_crew_management.controller;

import com.gws.project_crew_management.dto.request.CrewRequest;
import com.gws.project_crew_management.dto.response.*;
import com.gws.project_crew_management.service.CrewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/crews")
@RequiredArgsConstructor
public class CrewController {

    private final CrewService crewService;

    @GetMapping
    public ResponseEntity<Page<CrewResponse>> getAllCrews(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String rank,
            @RequestParam(required = false) String vesselId,
            @RequestParam(required = false) Boolean isActive,
            Pageable pageable) {
        return ResponseEntity.ok(crewService.getAllCrews(search, rank, vesselId, isActive, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CrewResponse> getCrewById(@PathVariable String id) {
        return ResponseEntity.ok(crewService.getCrewById(id));
    }

    @GetMapping("/seaman-code/{seamanCode}")
    public ResponseEntity<CrewResponse> getCrewBySeamanCode(@PathVariable String seamanCode) {
        return ResponseEntity.ok(crewService.getCrewBySeamanCode(seamanCode));
    }

    @PostMapping
    public ResponseEntity<CrewResponse> createCrew(@Valid @RequestBody CrewRequest crewRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(crewService.createCrew(crewRequest));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CrewResponse> updateCrew(@PathVariable String id, @Valid @RequestBody CrewRequest crewRequest) {
        return ResponseEntity.ok(crewService.updateCrew(id, crewRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCrew(@PathVariable String id) {
        crewService.deleteCrew(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/profile-image")
    public ResponseEntity<String> uploadProfileImage(
            @PathVariable String id,
            @RequestParam("file") MultipartFile file) {
        return ResponseEntity.ok(crewService.uploadProfileImage(id, file));
    }

    @GetMapping("/{id}/certificates")
    public ResponseEntity<Page<CertificateResponse>> getCrewCertificates(
            @PathVariable String id,
            Pageable pageable) {
        return ResponseEntity.ok(crewService.getCrewCertificates(id, pageable));
    }

    @GetMapping("/{id}/contracts")
    public ResponseEntity<Page<ContractResponse>> getCrewContracts(
            @PathVariable String id,
            Pageable pageable) {
        return ResponseEntity.ok(crewService.getCrewContracts(id, pageable));
    }

    @GetMapping("/{id}/family")
    public ResponseEntity<Page<FamilyResponse>> getCrewFamily(
            @PathVariable String id,
            Pageable pageable) {
        return ResponseEntity.ok(crewService.getCrewFamily(id, pageable));
    }

    @GetMapping("/{id}/injuries")
    public ResponseEntity<Page<InjuryResponse>> getCrewInjuries(
            @PathVariable String id,
            Pageable pageable) {
        return ResponseEntity.ok(crewService.getCrewInjuries(id, pageable));
    }

    @GetMapping("/{id}/accidents")
    public ResponseEntity<Page<AccidentResponse>> getCrewAccidents(
            @PathVariable String id,
            Pageable pageable) {
        return ResponseEntity.ok(crewService.getCrewAccidents(id, pageable));
    }

    @GetMapping("/{id}/qualifications")
    public ResponseEntity<Page<QualificationResponse>> getCrewQualifications(
            @PathVariable String id,
            Pageable pageable) {
        return ResponseEntity.ok(crewService.getCrewQualifications(id, pageable));
    }
}