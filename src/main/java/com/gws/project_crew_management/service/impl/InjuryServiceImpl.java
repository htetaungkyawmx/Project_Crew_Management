package com.gws.project_crew_management.service.impl;

import com.gws.project_crew_management.dto.request.InjuryRequest;
import com.gws.project_crew_management.dto.response.InjuryResponse;
import com.gws.project_crew_management.dto.response.InjuryStatistics;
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

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class InjuryServiceImpl implements InjuryService {

    private final InjuryRepository injuryRepository;
    private final CrewRepository crewRepository;
    private final InjuryMapper injuryMapper;

    @Override
    @Transactional
    public InjuryResponse createInjury(InjuryRequest request) {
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

    @Override
    @Transactional
    public InjuryResponse updateInjury(String id, InjuryRequest request) {
        Injury existing = injuryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Injury record not found with ID: " + id));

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

    @Override
    @Transactional
    public void deleteInjury(String id) {
        injuryRepository.deleteById(id);
        log.info("Injury record deleted successfully with ID: {}", id);
    }

    @Override
    public InjuryResponse getInjuryById(String id) {
        Injury injury = injuryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Injury record not found with ID: " + id));
        return injuryMapper.toResponse(injury);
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

    @Override
    public InjuryStatistics getInjuryStatistics() {
        long total = injuryRepository.count();
        long underTreatment = injuryRepository.countByRecoveryDateIsNull();
        long recovered = injuryRepository.countByRecoveryDateBefore(LocalDate.now());
        long workRelated = injuryRepository.countByIsWorkRelated(true);
        long nonWorkRelated = injuryRepository.countByIsWorkRelated(false);

        return InjuryStatistics.builder()
                .totalInjuries(total)
                .underTreatment(underTreatment)
                .recovered(recovered)
                .workRelated(workRelated)
                .nonWorkRelated(nonWorkRelated)
                .build();
    }

    @Override
    public InjuryStatistics getInjuryStatisticsByCrew(String crewId) {
        long total = injuryRepository.countByCrewId(crewId);
        long underTreatment = injuryRepository.countByCrewIdAndRecoveryDateIsNull(crewId);
        long recovered = injuryRepository.countByCrewIdAndRecoveryDateBefore(crewId, LocalDate.now());
        long workRelated = injuryRepository.countByCrewIdAndIsWorkRelated(crewId, true);
        long nonWorkRelated = injuryRepository.countByCrewIdAndIsWorkRelated(crewId, false);

        return InjuryStatistics.builder()
                .totalInjuries(total)
                .underTreatment(underTreatment)
                .recovered(recovered)
                .workRelated(workRelated)
                .nonWorkRelated(nonWorkRelated)
                .build();
    }
}