package com.gws.project_crew_management.controller;

import com.gws.project_crew_management.dto.request.ContractRequest;
import com.gws.project_crew_management.dto.response.ContractResponse;
import com.gws.project_crew_management.dto.response.ContractStatistics;
import com.gws.project_crew_management.service.ContractService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/contracts")
@RequiredArgsConstructor
public class ContractController {

    private final ContractService contractService;

    @GetMapping
    public ResponseEntity<Page<ContractResponse>> getAllContracts(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String crewId,
            @RequestParam(required = false) String vesselId,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Boolean isActive,
            Pageable pageable) {
        return ResponseEntity.ok(contractService.getAllContracts(search, crewId, vesselId, status, isActive, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContractResponse> getContractById(@PathVariable String id) {
        return ResponseEntity.ok(contractService.getContractById(id));
    }

    @PostMapping
    public ResponseEntity<ContractResponse> createContract(@Valid @RequestBody ContractRequest contractRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(contractService.createContract(contractRequest));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContractResponse> updateContract(@PathVariable String id, @Valid @RequestBody ContractRequest contractRequest) {
        return ResponseEntity.ok(contractService.updateContract(id, contractRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContract(@PathVariable String id) {
        contractService.deleteContract(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/crew/{crewId}/active")
    public ResponseEntity<ContractResponse> getActiveContractByCrew(@PathVariable String crewId) {
        return ResponseEntity.ok(contractService.getActiveContractByCrew(crewId));
    }

    @GetMapping("/expiring")
    public ResponseEntity<Page<ContractResponse>> getExpiringContracts(
            @RequestParam(defaultValue = "30") int days,
            Pageable pageable) {
        return ResponseEntity.ok(contractService.getExpiringContracts(days, pageable));
    }

    @GetMapping("/statistics")
    public ResponseEntity<ContractStatistics> getContractStatistics() {
        return ResponseEntity.ok(contractService.getContractStatistics());
    }
}