package com.gws.project_crew_management.service.impl;

import com.gws.project_crew_management.dto.request.InjuryRequest;
import com.gws.project_crew_management.dto.response.InjuryResponse;
import com.gws.project_crew_management.entity.Injury;
import com.gws.project_crew_management.entity.Crew;
import com.gws.project_crew_management.exception.ResourceNotFoundException;
import com.gws.project_crew_management.mapper.InjuryMapper;
import com.gws.project_crew_management.repository.InjuryRepository;
import com.gws.project_crew_management.repository.CrewRepository;
import com.gws.project_crew_management.service.InjuryService;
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
public class InjuryServiceImpl implements InjuryService {

    private final InjuryRepository injuryRepository;
    private final CrewRepository crewRepository;
    private final InjuryMapper injuryMapper;

    @Transactional
    public InjuryResponse create(InjuryRequest request) {
        Crew crew = crewRepository.findById(request.getCrewId())
                .orElseThrow(() -> new ResourceNotFoundException("Crew not found with ID: " + request.getCrewId()));

        Injury injury = injuryMapper.toEntity(request);
        injury.setCrew(crew);
        injury.setCreatedAt(LocalDateTime.now());
        injury.setUpdatedAt(LocalDateTime.now());

        Injury savedInjury = injuryRepository.save(injury);
        log.info("Injury record created successfully with ID: {}", savedInjury.getId());
        return injuryMapper.toResponse(savedInjury);
    }

    @Transactional
    public InjuryResponse update(String id, InjuryRequest request) {
        Injury existing = injuryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Injury record not found with ID: " + id));

        // Update crew if changed
        if (!existing.getCrew().getId().equals(request.getCrewId())) {
            Crew newCrew = crewRepository.findById(request.getCrewId())
                    .orElseThrow(() -> new ResourceNotFoundException("Crew not found with ID: " + request.getCrewId()));
            existing.setCrew(newCrew);
        }

        injuryMapper.updateEntity(request, existing);
        existing.setUpdatedAt(LocalDateTime.now());

        Injury updated = injuryRepository.save(existing);
        log.info("Injury record updated successfully with ID: {}", updated.getId());
        return injuryMapper.toResponse(updated);
    }

    @Transactional
    public void delete(String id) {
        injuryRepository.deleteById(id);
        log.info("Injury record deleted successfully with ID: {}", id);
    }

    public InjuryResponse getById(String id) {
        Injury injury = injuryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Injury record not found with ID: " + id));
        return injuryMapper.toResponse(injury);
    }

    public Page<InjuryResponse> getAll(Pageable pageable) {
        return injuryRepository.findAll(pageable)
                .map(injuryMapper::toResponse);
    }

    @Override
    public InjuryResponse createInjury(InjuryRequest request) {
        return create(request);
    }

    @Override
    public InjuryResponse updateInjury(String id, InjuryRequest request) {
        return update(id, request);
    }

    @Override
    public void deleteInjury(String id) {
        delete(id);
    }

    @Override
    public InjuryResponse getInjuryById(String id) {
        return getById(id);
    }

    @Override
    public Page<InjuryResponse> getAllInjuries(String search, String crewId, Boolean isWorkRelated, Pageable pageable) {
        Page<Injury> injuries;

        if (search != null && !search.isEmpty()) {
            injuries = injuryRepository.searchInjuries(search, pageable);
        } else if (crewId != null && !crewId.isEmpty()) {
            injuries = injuryRepository.findByCrewId(crewId, pageable);
        } else if (isWorkRelated != null) {
            injuries = injuryRepository.findByIsWorkRelated(isWorkRelated, pageable);
        } else {
            injuries = injuryRepository.findAll(pageable);
        }

        return injuries.map(injuryMapper::toResponse);
    }

    @Override
    public Page<InjuryResponse> getInjuriesByCrew(String crewId, Pageable pageable) {
        return injuryRepository.findByCrewId(crewId, pageable)
                .map(injuryMapper::toResponse);
    }
}