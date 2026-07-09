package com.gws.project_crew_management.controller;

import com.gws.project_crew_management.dto.request.AccidentRequest;
import com.gws.project_crew_management.dto.response.AccidentResponse;
import com.gws.project_crew_management.service.AccidentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accidents")
@RequiredArgsConstructor
public class AccidentController {

    private final AccidentService accidentService;

    @GetMapping
    public ResponseEntity<Page<AccidentResponse>> getAllAccidents(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String crewId,
            @RequestParam(required = false) String accidentType,
            Pageable pageable) {
        return ResponseEntity.ok(accidentService.getAllAccidents(search, crewId, accidentType, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccidentResponse> getAccidentById(@PathVariable String id) {
        return ResponseEntity.ok(accidentService.getAccidentById(id));
    }

    @GetMapping("/crew/{crewId}")
    public ResponseEntity<Page<AccidentResponse>> getAccidentsByCrew(
            @PathVariable String crewId,
            Pageable pageable) {
        return ResponseEntity.ok(accidentService.getAccidentsByCrew(crewId, pageable));
    }

    @PostMapping
    public ResponseEntity<AccidentResponse> createAccident(@Valid @RequestBody AccidentRequest accidentRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(accidentService.createAccident(accidentRequest));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccidentResponse> updateAccident(@PathVariable String id, @Valid @RequestBody AccidentRequest accidentRequest) {
        return ResponseEntity.ok(accidentService.updateAccident(id, accidentRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccident(@PathVariable String id) {
        accidentService.deleteAccident(id);
        return ResponseEntity.noContent().build();
    }
}