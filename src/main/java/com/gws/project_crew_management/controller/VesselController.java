package com.gws.project_crew_management.controller;

import com.gws.project_crew_management.dto.request.VesselRequest;
import com.gws.project_crew_management.dto.response.VesselResponse;
import com.gws.project_crew_management.service.VesselService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/vessels")
@RequiredArgsConstructor
public class VesselController {

    private final VesselService vesselService;

    @GetMapping
    public ResponseEntity<Page<VesselResponse>> getAllVessels(Pageable pageable) {
        return ResponseEntity.ok(vesselService.getAllVessels(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<VesselResponse> getVesselById(@PathVariable String id) {
        return ResponseEntity.ok(vesselService.getVesselById(id));
    }

    @PostMapping
    public ResponseEntity<VesselResponse> createVessel(@Valid @RequestBody VesselRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vesselService.createVessel(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VesselResponse> updateVessel(@PathVariable String id, @Valid @RequestBody VesselRequest request) {
        return ResponseEntity.ok(vesselService.updateVessel(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVessel(@PathVariable String id) {
        vesselService.deleteVessel(id);
        return ResponseEntity.noContent().build();
    }
}