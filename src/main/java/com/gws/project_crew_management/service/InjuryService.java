package com.gws.project_crew_management.service;

import com.gws.project_crew_management.dto.request.InjuryRequest;
import com.gws.project_crew_management.dto.response.InjuryResponse;
import com.gws.project_crew_management.dto.response.InjuryStatistics;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface InjuryService {
    InjuryResponse createInjury(InjuryRequest request);
    InjuryResponse updateInjury(String id, InjuryRequest request);
    void deleteInjury(String id);
    InjuryResponse getInjuryById(String id);
    Page<InjuryResponse> getAllInjuries(String search, String crewId, Boolean isWorkRelated, Pageable pageable);
    Page<InjuryResponse> getInjuriesByCrew(String crewId, Pageable pageable);
    InjuryStatistics getInjuryStatistics();
    InjuryStatistics getInjuryStatisticsByCrew(String crewId);
}