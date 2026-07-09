package com.gws.project_crew_management.service;

import com.gws.project_crew_management.dto.request.AccidentRequest;
import com.gws.project_crew_management.dto.response.AccidentResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AccidentService {

    AccidentResponse createAccident(AccidentRequest request);
    AccidentResponse updateAccident(String id, AccidentRequest request);
    void deleteAccident(String id);
    AccidentResponse getAccidentById(String id);

    Page<AccidentResponse> getAllAccidents(String search, String crewId, String accidentType, Pageable pageable);
    Page<AccidentResponse> getAccidentsByCrew(String crewId, Pageable pageable);
}