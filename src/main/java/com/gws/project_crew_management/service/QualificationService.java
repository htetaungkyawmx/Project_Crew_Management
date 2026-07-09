package com.gws.project_crew_management.service;

import com.gws.project_crew_management.dto.request.QualificationRequest;
import com.gws.project_crew_management.dto.response.QualificationResponse;
import com.gws.project_crew_management.entity.Qualification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

public interface QualificationService {
    QualificationResponse createQualification(QualificationRequest request);
    QualificationResponse updateQualification(String id, QualificationRequest request);
    void deleteQualification(String id);
    QualificationResponse getQualificationById(String id);
    Page<QualificationResponse> getAllQualifications(String search, String crewId, Pageable pageable);
    Page<QualificationResponse> getQualificationsByCrew(String crewId, Pageable pageable);
    String uploadQualificationFile(String qualificationId, MultipartFile file);
}