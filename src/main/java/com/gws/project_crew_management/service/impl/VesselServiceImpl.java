package com.gws.project_crew_management.service.impl;

import com.gws.project_crew_management.dto.request.VesselRequest;
import com.gws.project_crew_management.dto.response.VesselResponse;
import com.gws.project_crew_management.entity.Vessel;
import com.gws.project_crew_management.exception.BadRequestException;
import com.gws.project_crew_management.exception.ResourceNotFoundException;
import com.gws.project_crew_management.mapper.VesselMapper;
import com.gws.project_crew_management.repository.VesselRepository;
import com.gws.project_crew_management.service.VesselService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class VesselServiceImpl implements VesselService {

    private final VesselRepository vesselRepository;
    private final VesselMapper vesselMapper;

    @Override
    @Transactional
    public VesselResponse createVessel(VesselRequest request) {
        // Check if IMO number already exists (if provided)
        if (request.getImoNumber() != null && !request.getImoNumber().isEmpty()) {
            if (vesselRepository.findByImoNumber(request.getImoNumber()).isPresent()) {
                throw new BadRequestException("Vessel with IMO number " + request.getImoNumber() + " already exists");
            }
        }

        Vessel vessel = vesselMapper.toEntity(request);
        vessel.setCreatedAt(LocalDateTime.now());
        vessel.setUpdatedAt(LocalDateTime.now());
        vessel.setActive(true);

        Vessel saved = vesselRepository.save(vessel);
        log.info("Vessel created successfully with ID: {}", saved.getId());
        return vesselMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public VesselResponse updateVessel(String id, VesselRequest request) {
        Vessel existing = vesselRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vessel not found with ID: " + id));

        // Check IMO uniqueness if changed
        if (request.getImoNumber() != null && !request.getImoNumber().isEmpty() &&
                !request.getImoNumber().equals(existing.getImoNumber())) {
            if (vesselRepository.findByImoNumber(request.getImoNumber()).isPresent()) {
                throw new BadRequestException("Vessel with IMO number " + request.getImoNumber() + " already exists");
            }
        }

        vesselMapper.updateEntity(request, existing);
        existing.setUpdatedAt(LocalDateTime.now());

        Vessel updated = vesselRepository.save(existing);
        log.info("Vessel updated successfully with ID: {}", updated.getId());
        return vesselMapper.toResponse(updated);
    }

    @Override
    @Transactional
    public void deleteVessel(String id) {
        Vessel vessel = vesselRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vessel not found with ID: " + id));
        vessel.setActive(false);
        vesselRepository.save(vessel);
        log.info("Vessel deactivated successfully with ID: {}", id);
    }

    @Override
    public VesselResponse getVesselById(String id) {
        Vessel vessel = vesselRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vessel not found with ID: " + id));
        return vesselMapper.toResponse(vessel);
    }

    @Override
    public Page<VesselResponse> getAllVessels(Pageable pageable) {
        return vesselRepository.findAll(pageable).map(vesselMapper::toResponse);
    }
}