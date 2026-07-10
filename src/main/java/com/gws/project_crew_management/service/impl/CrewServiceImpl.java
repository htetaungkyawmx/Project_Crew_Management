package com.gws.project_crew_management.service.impl;

import com.gws.project_crew_management.dto.request.CrewRequest;
import com.gws.project_crew_management.dto.response.*;
import com.gws.project_crew_management.entity.Crew;
import com.gws.project_crew_management.entity.Vessel;
import com.gws.project_crew_management.exception.BadRequestException;
import com.gws.project_crew_management.exception.ResourceNotFoundException;
import com.gws.project_crew_management.mapper.CrewMapper;
import com.gws.project_crew_management.repository.*;
import com.gws.project_crew_management.service.CrewService;
import com.gws.project_crew_management.util.FileUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class CrewServiceImpl implements CrewService {

    private final CrewRepository crewRepository;
    private final CrewMapper crewMapper;
    private final FileUtils fileUtils;
    private final VesselRepository vesselRepository;

    @Override
    @Transactional
    public CrewResponse createCrew(CrewRequest request) {
        if (crewRepository.existsBySeamanCode(request.getSeamanCode())) {
            throw new BadRequestException("Seaman code already exists: " + request.getSeamanCode());
        }

        Crew crew = crewMapper.toEntity(request);
        crew.setFullName(request.getFirstName() + " " + request.getLastName());
        crew.setCreatedAt(LocalDateTime.now());
        crew.setUpdatedAt(LocalDateTime.now());

        if (request.getCurrentVesselId() != null && !request.getCurrentVesselId().isEmpty()) {
            Vessel vessel = vesselRepository.findById(request.getCurrentVesselId())
                    .orElseThrow(() -> new ResourceNotFoundException("Vessel not found with ID: " + request.getCurrentVesselId()));
            crew.setCurrentVessel(vessel);
        }

        Crew savedCrew = crewRepository.save(crew);
        log.info("Crew created successfully with ID: {}", savedCrew.getId());
        return crewMapper.toResponse(savedCrew);
    }

    @Override
    @Transactional
    public CrewResponse updateCrew(String id, CrewRequest request) {
        Crew existingCrew = crewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Crew not found with ID: " + id));

        if (!existingCrew.getSeamanCode().equals(request.getSeamanCode()) &&
                crewRepository.existsBySeamanCode(request.getSeamanCode())) {
            throw new BadRequestException("Seaman code already exists: " + request.getSeamanCode());
        }

        crewMapper.updateEntity(request, existingCrew);
        existingCrew.setUpdatedAt(LocalDateTime.now());

        if (request.getCurrentVesselId() != null) {
            if (request.getCurrentVesselId().isEmpty()) {
                existingCrew.setCurrentVessel(null);
            } else {
                Vessel vessel = vesselRepository.findById(request.getCurrentVesselId())
                        .orElseThrow(() -> new ResourceNotFoundException("Vessel not found with ID: " + request.getCurrentVesselId()));
                existingCrew.setCurrentVessel(vessel);
            }
        }

        Crew updatedCrew = crewRepository.save(existingCrew);
        log.info("Crew updated successfully with ID: {}", updatedCrew.getId());
        return crewMapper.toResponse(updatedCrew);
    }

    @Override
    @Transactional
    public void deleteCrew(String id) {
        Crew crew = crewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Crew not found with ID: " + id));
        crew.setActive(false);
        crewRepository.save(crew);
        log.info("Crew deactivated successfully with ID: {}", id);
    }

    @Override
    public CrewResponse getCrewById(String id) {
        Crew crew = crewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Crew not found with ID: " + id));
        return crewMapper.toResponse(crew);
    }

    @Override
    public Page<CrewResponse> getAllCrews(String search, String rank, String vesselId, Boolean isActive, Pageable pageable) {
        Page<Crew> crews;

        if (search != null && !search.isEmpty()) {
            crews = crewRepository.searchCrews(search, pageable);
        } else if (rank != null && !rank.isEmpty()) {
            crews = crewRepository.findByCrewRank(rank, pageable);
        } else if (vesselId != null && !vesselId.isEmpty()) {
            crews = crewRepository.findByCurrentVesselId(vesselId, pageable);
        } else if (isActive != null) {
            crews = crewRepository.findByIsActive(isActive, pageable);
        } else {
            crews = crewRepository.findAll(pageable);
        }

        return crews.map(crewMapper::toResponse);
    }

    @Override
    public CrewResponse getCrewBySeamanCode(String seamanCode) {
        Crew crew = crewRepository.findBySeamanCode(seamanCode)
                .orElseThrow(() -> new ResourceNotFoundException("Crew not found with seaman code: " + seamanCode));
        return crewMapper.toResponse(crew);
    }

    @Override
    @Transactional
    public String uploadProfileImage(String crewId, MultipartFile file) {
        Crew crew = crewRepository.findById(crewId)
                .orElseThrow(() -> new ResourceNotFoundException("Crew not found with ID: " + crewId));

        String fileName = fileUtils.saveFile(file, "profiles/" + crewId);
        crew.setProfileImageUrl(fileName);
        crewRepository.save(crew);

        return fileName;
    }

    @Override
    public Page<CertificateResponse> getCrewCertificates(String crewId, Pageable pageable) {
        return Page.empty();
    }

    @Override
    public Page<ContractResponse> getCrewContracts(String crewId, Pageable pageable) {
        return Page.empty();
    }

    @Override
    public Page<FamilyResponse> getCrewFamily(String crewId, Pageable pageable) {
        return Page.empty();
    }

    @Override
    public Page<InjuryResponse> getCrewInjuries(String crewId, Pageable pageable) {
        return Page.empty();
    }

    @Override
    public Page<AccidentResponse> getCrewAccidents(String crewId, Pageable pageable) {
        return Page.empty();
    }

    @Override
    public Page<QualificationResponse> getCrewQualifications(String crewId, Pageable pageable) {
        return Page.empty();
    }
}