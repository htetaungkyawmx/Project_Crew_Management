package com.gws.project_crew_management.controller;

import com.gws.project_crew_management.dto.request.InjuryRequest;
import com.gws.project_crew_management.dto.response.InjuryResponse;
import com.gws.project_crew_management.dto.response.InjuryStatistics;
import com.gws.project_crew_management.service.InjuryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/injuries")
@RequiredArgsConstructor
public class InjuryController {

    private final InjuryService injuryService;

    @GetMapping
    public ResponseEntity<Page<InjuryResponse>> getAllInjuries(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String crewId,
            @RequestParam(required = false) Boolean isWorkRelated,
            Pageable pageable) {
        return ResponseEntity.ok(injuryService.getAllInjuries(search, crewId, isWorkRelated, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<InjuryResponse> getInjuryById(@PathVariable String id) {
        return ResponseEntity.ok(injuryService.getInjuryById(id));
    }

    @GetMapping("/crew/{crewId}")
    public ResponseEntity<Page<InjuryResponse>> getInjuriesByCrew(
            @PathVariable String crewId,
            Pageable pageable) {
        return ResponseEntity.ok(injuryService.getInjuriesByCrew(crewId, pageable));
    }

    @GetMapping("/statistics")
    public ResponseEntity<InjuryStatistics> getInjuryStatistics() {
        return ResponseEntity.ok(injuryService.getInjuryStatistics());
    }

    @GetMapping("/statistics/crew/{crewId}")
    public ResponseEntity<InjuryStatistics> getInjuryStatisticsByCrew(@PathVariable String crewId) {
        return ResponseEntity.ok(injuryService.getInjuryStatisticsByCrew(crewId));
    }

    @PostMapping
    public ResponseEntity<InjuryResponse> createInjury(@Valid @RequestBody InjuryRequest injuryRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(injuryService.createInjury(injuryRequest));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InjuryResponse> updateInjury(@PathVariable String id, @Valid @RequestBody InjuryRequest injuryRequest) {
        return ResponseEntity.ok(injuryService.updateInjury(id, injuryRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInjury(@PathVariable String id) {
        injuryService.deleteInjury(id);
        return ResponseEntity.noContent().build();
    }
}