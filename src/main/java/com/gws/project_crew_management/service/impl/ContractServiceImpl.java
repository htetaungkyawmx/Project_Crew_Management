package com.gws.project_crew_management.service.impl;

import com.gws.project_crew_management.dto.request.ContractRequest;
import com.gws.project_crew_management.dto.response.ContractResponse;
import com.gws.project_crew_management.dto.response.ContractStatistics;
import com.gws.project_crew_management.entity.Contract;
import com.gws.project_crew_management.entity.Crew;
import com.gws.project_crew_management.entity.Vessel;
import com.gws.project_crew_management.enums.ContractStatus;
import com.gws.project_crew_management.exception.BadRequestException;
import com.gws.project_crew_management.exception.ResourceNotFoundException;
import com.gws.project_crew_management.mapper.ContractMapper;
import com.gws.project_crew_management.repository.ContractRepository;
import com.gws.project_crew_management.repository.CrewRepository;
import com.gws.project_crew_management.repository.VesselRepository;
import com.gws.project_crew_management.service.ContractService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class ContractServiceImpl implements ContractService {

    private final ContractRepository contractRepository;
    private final CrewRepository crewRepository;
    private final VesselRepository vesselRepository;
    private final ContractMapper contractMapper;

    @Override
    @Transactional
    public ContractResponse createContract(ContractRequest request) {

        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new BadRequestException("End date must be after start date");
        }

        Crew crew = crewRepository.findById(request.getCrewId())
                .orElseThrow(() -> new ResourceNotFoundException("Crew not found with ID: " + request.getCrewId()));

        Vessel vessel = vesselRepository.findById(request.getVesselId())
                .orElseThrow(() -> new ResourceNotFoundException("Vessel not found with ID: " + request.getVesselId()));

        if (contractRepository.existsByCrewIdAndStatus(crew.getId(), ContractStatus.ACTIVE.name())) {
            throw new BadRequestException("Crew already has an active contract");
        }

        Contract contract = contractMapper.toEntity(request);
        contract.setCrew(crew);
        contract.setVessel(vessel);
        contract.setCreatedAt(LocalDateTime.now());
        contract.setUpdatedAt(LocalDateTime.now());

        // Generate contract number if not provided
        if (contract.getContractNumber() == null || contract.getContractNumber().isEmpty()) {
            contract.setContractNumber(generateContractNumber(crew, vessel));
        }

        Contract savedContract = contractRepository.save(contract);
        log.info("Contract created successfully with ID: {}", savedContract.getId());
        return contractMapper.toResponse(savedContract);
    }

    @Override
    @Transactional
    public ContractResponse updateContract(String id, ContractRequest request) {
        Contract existing = contractRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contract not found with ID: " + id));

        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new BadRequestException("End date must be after start date");
        }

        if (!existing.getCrew().getId().equals(request.getCrewId())) {
            Crew newCrew = crewRepository.findById(request.getCrewId())
                    .orElseThrow(() -> new ResourceNotFoundException("Crew not found with ID: " + request.getCrewId()));
            existing.setCrew(newCrew);
        }

        if (!existing.getVessel().getId().equals(request.getVesselId())) {
            Vessel newVessel = vesselRepository.findById(request.getVesselId())
                    .orElseThrow(() -> new ResourceNotFoundException("Vessel not found with ID: " + request.getVesselId()));
            existing.setVessel(newVessel);
        }

        contractMapper.updateEntity(request, existing);
        existing.setUpdatedAt(LocalDateTime.now());

        Contract updated = contractRepository.save(existing);
        log.info("Contract updated successfully with ID: {}", updated.getId());
        return contractMapper.toResponse(updated);
    }

    @Override
    @Transactional
    public void deleteContract(String id) {
        Contract contract = contractRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contract not found with ID: " + id));
        contract.setActive(false);
        contractRepository.save(contract);
        log.info("Contract deactivated successfully with ID: {}", id);
    }

    @Override
    public ContractResponse getContractById(String id) {
        Contract contract = contractRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contract not found with ID: " + id));
        return contractMapper.toResponse(contract);
    }

    @Override
    public Page<ContractResponse> getAllContracts(String search, String crewId, String vesselId, String status, Boolean isActive, Pageable pageable) {
        Page<Contract> contracts;

        if (search != null && !search.isEmpty()) {
            contracts = contractRepository.searchContracts(search, pageable);
        } else if (crewId != null && !crewId.isEmpty()) {
            contracts = contractRepository.findByCrewId(crewId, pageable);
        } else if (vesselId != null && !vesselId.isEmpty()) {
            contracts = contractRepository.findByVesselId(vesselId, pageable);
        } else if (status != null && !status.isEmpty()) {
            contracts = contractRepository.findByStatus(status, pageable);
        } else if (isActive != null) {
            contracts = contractRepository.findByIsActive(isActive, pageable);
        } else {
            contracts = contractRepository.findAll(pageable);
        }

        return contracts.map(contractMapper::toResponse);
    }

    @Override
    public ContractResponse getActiveContractByCrew(String crewId) {
        Contract contract = contractRepository.findByCrewIdAndStatus(crewId, ContractStatus.ACTIVE)
                .orElseThrow(() -> new ResourceNotFoundException("No active contract found for crew ID: " + crewId));
        return contractMapper.toResponse(contract);
    }

    @Override
    public Page<ContractResponse> getExpiringContracts(int days, Pageable pageable) {
        LocalDate today = LocalDate.now();
        LocalDate futureDate = today.plusDays(days);
        return contractRepository.findByEndDateBetween(today, futureDate, pageable)
                .map(contractMapper::toResponse);
    }

    @Override
    public ContractStatistics getContractStatistics() {
        long total = contractRepository.count();
        long active = contractRepository.countByStatus(ContractStatus.ACTIVE.name());
        long completed = contractRepository.countByStatus(ContractStatus.COMPLETED.name());
        long expired = contractRepository.countByStatus(ContractStatus.EXPIRED.name());

        LocalDate today = LocalDate.now();
        LocalDate thirtyDaysLater = today.plusDays(30);
        long expiringSoon = contractRepository.countByEndDateBetween(today, thirtyDaysLater);

        return ContractStatistics.builder()
                .totalContracts(total)
                .activeContracts(active)
                .completedContracts(completed)
                .expiredContracts(expired)
                .expiringSoon(expiringSoon)
                .build();
    }

    private String generateContractNumber(Crew crew, Vessel vessel) {
        String prefix = "CTR";
        String year = String.valueOf(LocalDate.now().getYear());
        String seamanCode = crew.getSeamanCode().substring(0, Math.min(4, crew.getSeamanCode().length()));
        String vesselName = vessel.getVesselName().substring(0, Math.min(3, vessel.getVesselName().length()));
        long count = contractRepository.count() + 1;
        return String.format("%s-%s-%s-%s-%04d", prefix, year, seamanCode, vesselName, count);
    }
}