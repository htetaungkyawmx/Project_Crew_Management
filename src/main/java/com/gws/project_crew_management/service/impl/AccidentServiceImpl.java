package com.gws.project_crew_management.service.impl;

import com.gws.project_crew_management.dto.request.AccidentRequest;
import com.gws.project_crew_management.dto.response.AccidentResponse;
import com.gws.project_crew_management.entity.Accident;
import com.gws.project_crew_management.entity.Crew;
import com.gws.project_crew_management.exception.ResourceNotFoundException;
import com.gws.project_crew_management.mapper.AccidentMapper;
import com.gws.project_crew_management.repository.AccidentRepository;
import com.gws.project_crew_management.repository.CrewRepository;
import com.gws.project_crew_management.service.AccidentService;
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
public class AccidentServiceImpl implements AccidentService {

    private final AccidentRepository accidentRepository;
    private final CrewRepository crewRepository;
    private final AccidentMapper accidentMapper;

    @Transactional
    public AccidentResponse create(AccidentRequest request) {
        Crew crew = crewRepository.findById(request.getCrewId())
                .orElseThrow(() -> new ResourceNotFoundException("Crew not found with ID: " + request.getCrewId()));

        Accident accident = accidentMapper.toEntity(request);
        accident.setCrew(crew);
        accident.setCreatedAt(LocalDateTime.now());
        accident.setUpdatedAt(LocalDateTime.now());

        Accident savedAccident = accidentRepository.save(accident);
        log.info("Accident record created successfully with ID: {}", savedAccident.getId());
        return accidentMapper.toResponse(savedAccident);
    }

    @Transactional
    public AccidentResponse update(String id, AccidentRequest request) {
        Accident existing = accidentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Accident record not found with ID: " + id));

        // Update crew if changed
        if (!existing.getCrew().getId().equals(request.getCrewId())) {
            Crew newCrew = crewRepository.findById(request.getCrewId())
                    .orElseThrow(() -> new ResourceNotFoundException("Crew not found with ID: " + request.getCrewId()));
            existing.setCrew(newCrew);
        }

        accidentMapper.updateEntity(request, existing);
        existing.setUpdatedAt(LocalDateTime.now());

        Accident updated = accidentRepository.save(existing);
        log.info("Accident record updated successfully with ID: {}", updated.getId());
        return accidentMapper.toResponse(updated);
    }

    @Transactional
    public void delete(String id) {
        accidentRepository.deleteById(id);
        log.info("Accident record deleted successfully with ID: {}", id);
    }

    public AccidentResponse getById(String id) {
        Accident accident = accidentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Accident record not found with ID: " + id));
        return accidentMapper.toResponse(accident);
    }

    public Page<AccidentResponse> getAll(Pageable pageable) {
        return accidentRepository.findAll(pageable)
                .map(accidentMapper::toResponse);
    }

    @Override
    public AccidentResponse createAccident(AccidentRequest request) {
        return create(request);
    }

    @Override
    public AccidentResponse updateAccident(String id, AccidentRequest request) {
        return update(id, request);
    }

    @Override
    public void deleteAccident(String id) {
        delete(id);
    }

    @Override
    public AccidentResponse getAccidentById(String id) {
        return getById(id);
    }

    @Override
    public Page<AccidentResponse> getAllAccidents(String search, String crewId, String accidentType, Pageable pageable) {
        Page<Accident> accidents;

        if (search != null && !search.isEmpty()) {
            accidents = accidentRepository.searchAccidents(search, pageable);
        } else if (crewId != null && !crewId.isEmpty()) {
            accidents = accidentRepository.findByCrewId(crewId, pageable);
        } else if (accidentType != null && !accidentType.isEmpty()) {
            accidents = accidentRepository.findByAccidentType(accidentType, pageable);
        } else {
            accidents = accidentRepository.findAll(pageable);
        }

        return accidents.map(accidentMapper::toResponse);
    }

    @Override
    public Page<AccidentResponse> getAccidentsByCrew(String crewId, Pageable pageable) {
        return accidentRepository.findByCrewId(crewId, pageable)
                .map(accidentMapper::toResponse);
    }
}