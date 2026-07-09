package com.gws.project_crew_management.service.impl;

import com.gws.project_crew_management.dto.request.QualificationRequest;
import com.gws.project_crew_management.dto.response.QualificationResponse;
import com.gws.project_crew_management.entity.Qualification;
import com.gws.project_crew_management.entity.Crew;
import com.gws.project_crew_management.exception.ResourceNotFoundException;
import com.gws.project_crew_management.mapper.QualificationMapper;
import com.gws.project_crew_management.repository.QualificationRepository;
import com.gws.project_crew_management.repository.CrewRepository;
import com.gws.project_crew_management.service.QualificationService;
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
public class QualificationServiceImpl implements QualificationService {

    private final QualificationRepository qualificationRepository;
    private final CrewRepository crewRepository;
    private final QualificationMapper qualificationMapper;
    private final FileUtils fileUtils;

    @Transactional
    public QualificationResponse create(QualificationRequest request) {
        Crew crew = crewRepository.findById(request.getCrewId())
                .orElseThrow(() -> new ResourceNotFoundException("Crew not found with ID: " + request.getCrewId()));

        Qualification qualification = qualificationMapper.toEntity(request);
        qualification.setCrew(crew);
        qualification.setCreatedAt(LocalDateTime.now());
        qualification.setUpdatedAt(LocalDateTime.now());

        Qualification savedQualification = qualificationRepository.save(qualification);
        log.info("Qualification created successfully with ID: {}", savedQualification.getId());
        return qualificationMapper.toResponse(savedQualification);
    }

    @Transactional
    public QualificationResponse update(String id, QualificationRequest request) {
        Qualification existing = qualificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Qualification not found with ID: " + id));

        // Update crew if changed
        if (!existing.getCrew().getId().equals(request.getCrewId())) {
            Crew newCrew = crewRepository.findById(request.getCrewId())
                    .orElseThrow(() -> new ResourceNotFoundException("Crew not found with ID: " + request.getCrewId()));
            existing.setCrew(newCrew);
        }

        qualificationMapper.updateEntity(request, existing);
        existing.setUpdatedAt(LocalDateTime.now());

        Qualification updated = qualificationRepository.save(existing);
        log.info("Qualification updated successfully with ID: {}", updated.getId());
        return qualificationMapper.toResponse(updated);
    }

    @Transactional
    public void delete(String id) {
        Qualification qualification = qualificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Qualification not found with ID: " + id));

        qualification.setActive(false);
        qualificationRepository.save(qualification);
        log.info("Qualification deactivated successfully with ID: {}", id);
    }

    public QualificationResponse getById(String id) {
        Qualification qualification = qualificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Qualification not found with ID: " + id));
        return qualificationMapper.toResponse(qualification);
    }

    public Page<QualificationResponse> getAll(Pageable pageable) {
        return qualificationRepository.findAll(pageable)
                .map(qualificationMapper::toResponse);
    }

    @Override
    public QualificationResponse createQualification(QualificationRequest request) {
        return create(request);
    }

    @Override
    public QualificationResponse updateQualification(String id, QualificationRequest request) {
        return update(id, request);
    }

    @Override
    public void deleteQualification(String id) {
        delete(id);
    }

    @Override
    public QualificationResponse getQualificationById(String id) {
        return getById(id);
    }

    @Override
    public Page<QualificationResponse> getAllQualifications(String search, String crewId, Pageable pageable) {
        Page<Qualification> qualifications;

        if (search != null && !search.isEmpty()) {
            qualifications = qualificationRepository.searchQualifications(search, pageable);
        } else if (crewId != null && !crewId.isEmpty()) {
            qualifications = qualificationRepository.findByCrewId(crewId, pageable);
        } else {
            qualifications = qualificationRepository.findAll(pageable);
        }

        return qualifications.map(qualificationMapper::toResponse);
    }

    @Override
    public Page<QualificationResponse> getQualificationsByCrew(String crewId, Pageable pageable) {
        return qualificationRepository.findByCrewId(crewId, pageable)
                .map(qualificationMapper::toResponse);
    }

    @Override
    @Transactional
    public String uploadQualificationFile(String qualificationId, MultipartFile file) {
        Qualification qualification = qualificationRepository.findById(qualificationId)
                .orElseThrow(() -> new ResourceNotFoundException("Qualification not found with ID: " + qualificationId));

        String fileName = fileUtils.saveFile(file, "qualifications/" + qualificationId);
        qualification.setFileUrl(fileName);
        qualificationRepository.save(qualification);

        return fileName;
    }
}