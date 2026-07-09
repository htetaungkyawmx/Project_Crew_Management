package com.gws.project_crew_management.service;

import com.gws.project_crew_management.dto.request.FamilyRequest;
import com.gws.project_crew_management.dto.response.FamilyResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface FamilyService {

    FamilyResponse createFamilyMember(FamilyRequest request);
    FamilyResponse updateFamilyMember(String id, FamilyRequest request);
    void deleteFamilyMember(String id);
    FamilyResponse getFamilyMemberById(String id);

    Page<FamilyResponse> getAllFamilyMembers(String search, String crewId, Pageable pageable);
    Page<FamilyResponse> getFamilyMembersByCrew(String crewId, Pageable pageable);
}