package com.gws.project_crew_management.service.impl;

import com.gws.project_crew_management.dto.request.FamilyRequest;
import com.gws.project_crew_management.dto.response.FamilyResponse;
import com.gws.project_crew_management.entity.Family;
import com.gws.project_crew_management.entity.Crew;
import com.gws.project_crew_management.exception.ResourceNotFoundException;
import com.gws.project_crew_management.mapper.FamilyMapper;
import com.gws.project_crew_management.repository.FamilyRepository;
import com.gws.project_crew_management.repository.CrewRepository;
import com.gws.project_crew_management.service.FamilyService;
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
public class FamilyServiceImpl implements FamilyService {

    private final FamilyRepository familyRepository;
    private final CrewRepository crewRepository;
    private final FamilyMapper familyMapper;

    @Transactional
    public FamilyResponse create(FamilyRequest request) {
        Crew crew = crewRepository.findById(request.getCrewId())
                .orElseThrow(() -> new ResourceNotFoundException("Crew not found with ID: " + request.getCrewId()));

        Family family = familyMapper.toEntity(request);
        family.setCrew(crew);
        family.setCreatedAt(LocalDateTime.now());
        family.setUpdatedAt(LocalDateTime.now());

        Family savedFamily = familyRepository.save(family);
        log.info("Family member created successfully with ID: {}", savedFamily.getId());
        return familyMapper.toResponse(savedFamily);
    }

    @Transactional
    public FamilyResponse update(String id, FamilyRequest request) {
        Family existing = familyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Family member not found with ID: " + id));

        // Update crew if changed
        if (!existing.getCrew().getId().equals(request.getCrewId())) {
            Crew newCrew = crewRepository.findById(request.getCrewId())
                    .orElseThrow(() -> new ResourceNotFoundException("Crew not found with ID: " + request.getCrewId()));
            existing.setCrew(newCrew);
        }

        familyMapper.updateEntity(request, existing);
        existing.setUpdatedAt(LocalDateTime.now());

        Family updated = familyRepository.save(existing);
        log.info("Family member updated successfully with ID: {}", updated.getId());
        return familyMapper.toResponse(updated);
    }

    @Transactional
    public void delete(String id) {
        familyRepository.deleteById(id);
        log.info("Family member deleted successfully with ID: {}", id);
    }

    public FamilyResponse getById(String id) {
        Family family = familyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Family member not found with ID: " + id));
        return familyMapper.toResponse(family);
    }

    public Page<FamilyResponse> getAll(Pageable pageable) {
        return familyRepository.findAll(pageable)
                .map(familyMapper::toResponse);
    }

    @Override
    public FamilyResponse createFamilyMember(FamilyRequest request) {
        return create(request);
    }

    @Override
    public FamilyResponse updateFamilyMember(String id, FamilyRequest request) {
        return update(id, request);
    }

    @Override
    public void deleteFamilyMember(String id) {
        delete(id);
    }

    @Override
    public FamilyResponse getFamilyMemberById(String id) {
        return getById(id);
    }

    @Override
    public Page<FamilyResponse> getAllFamilyMembers(String search, String crewId, Pageable pageable) {
        Page<Family> families;

        if (search != null && !search.isEmpty()) {
            families = familyRepository.searchFamilyMembers(search, pageable);
        } else if (crewId != null && !crewId.isEmpty()) {
            families = familyRepository.findByCrewId(crewId, pageable);
        } else {
            families = familyRepository.findAll(pageable);
        }

        return families.map(familyMapper::toResponse);
    }

    @Override
    public Page<FamilyResponse> getFamilyMembersByCrew(String crewId, Pageable pageable) {
        return familyRepository.findByCrewId(crewId, pageable)
                .map(familyMapper::toResponse);
    }
}