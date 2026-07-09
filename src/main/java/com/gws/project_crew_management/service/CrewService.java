package com.gws.project_crew_management.service;

import com.gws.project_crew_management.dto.request.CrewRequest;
import com.gws.project_crew_management.dto.response.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

public interface CrewService {

    CrewResponse createCrew(CrewRequest request);
    CrewResponse updateCrew(String id, CrewRequest request);
    void deleteCrew(String id);
    CrewResponse getCrewById(String id);

    Page<CrewResponse> getAllCrews(String search, String rank, String vesselId, Boolean isActive, Pageable pageable);
    CrewResponse getCrewBySeamanCode(String seamanCode);
    String uploadProfileImage(String crewId, MultipartFile file);

    Page<CertificateResponse> getCrewCertificates(String crewId, Pageable pageable);
    Page<ContractResponse> getCrewContracts(String crewId, Pageable pageable);
    Page<FamilyResponse> getCrewFamily(String crewId, Pageable pageable);
    Page<InjuryResponse> getCrewInjuries(String crewId, Pageable pageable);
    Page<AccidentResponse> getCrewAccidents(String crewId, Pageable pageable);
    Page<QualificationResponse> getCrewQualifications(String crewId, Pageable pageable);
}