package com.gws.project_crew_management.controller;

import com.gws.project_crew_management.dto.request.QualificationRequest;
import com.gws.project_crew_management.dto.response.QualificationResponse;
import com.gws.project_crew_management.service.QualificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/qualifications")
@RequiredArgsConstructor
public class QualificationController {

    private final QualificationService qualificationService;

    @GetMapping
    public ResponseEntity<Page<QualificationResponse>> getAllQualifications(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String crewId,
            Pageable pageable) {
        return ResponseEntity.ok(qualificationService.getAllQualifications(search, crewId, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<QualificationResponse> getQualificationById(@PathVariable String id) {
        return ResponseEntity.ok(qualificationService.getQualificationById(id));
    }

    @GetMapping("/crew/{crewId}")
    public ResponseEntity<Page<QualificationResponse>> getQualificationsByCrew(
            @PathVariable String crewId,
            Pageable pageable) {
        return ResponseEntity.ok(qualificationService.getQualificationsByCrew(crewId, pageable));
    }

    @PostMapping
    public ResponseEntity<QualificationResponse> createQualification(@Valid @RequestBody QualificationRequest qualificationRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(qualificationService.createQualification(qualificationRequest));
    }

    @PutMapping("/{id}")
    public ResponseEntity<QualificationResponse> updateQualification(@PathVariable String id, @Valid @RequestBody QualificationRequest qualificationRequest) {
        return ResponseEntity.ok(qualificationService.updateQualification(id, qualificationRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQualification(@PathVariable String id) {
        qualificationService.deleteQualification(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/file")
    public ResponseEntity<String> uploadQualificationFile(
            @PathVariable String id,
            @RequestParam("file") MultipartFile file) {
        return ResponseEntity.ok(qualificationService.uploadQualificationFile(id, file));
    }
}