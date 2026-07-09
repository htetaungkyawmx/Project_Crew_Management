package com.gws.project_crew_management.controller;

import com.gws.project_crew_management.dto.request.FamilyRequest;
import com.gws.project_crew_management.dto.response.FamilyResponse;
import com.gws.project_crew_management.service.FamilyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/families")
@RequiredArgsConstructor
public class FamilyController {

    private final FamilyService familyService;

    @GetMapping
    public ResponseEntity<Page<FamilyResponse>> getAllFamilyMembers(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String crewId,
            Pageable pageable) {
        return ResponseEntity.ok(familyService.getAllFamilyMembers(search, crewId, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FamilyResponse> getFamilyMemberById(@PathVariable String id) {
        return ResponseEntity.ok(familyService.getFamilyMemberById(id));
    }

    @GetMapping("/crew/{crewId}")
    public ResponseEntity<Page<FamilyResponse>> getFamilyMembersByCrew(
            @PathVariable String crewId,
            Pageable pageable) {
        return ResponseEntity.ok(familyService.getFamilyMembersByCrew(crewId, pageable));
    }

    @PostMapping
    public ResponseEntity<FamilyResponse> createFamilyMember(@Valid @RequestBody FamilyRequest familyRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(familyService.createFamilyMember(familyRequest));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FamilyResponse> updateFamilyMember(@PathVariable String id, @Valid @RequestBody FamilyRequest familyRequest) {
        return ResponseEntity.ok(familyService.updateFamilyMember(id, familyRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFamilyMember(@PathVariable String id) {
        familyService.deleteFamilyMember(id);
        return ResponseEntity.noContent().build();
    }
}