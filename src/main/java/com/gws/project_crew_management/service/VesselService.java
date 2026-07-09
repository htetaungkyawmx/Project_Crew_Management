package com.gws.project_crew_management.service;

import com.gws.project_crew_management.dto.request.VesselRequest;
import com.gws.project_crew_management.dto.response.VesselResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface VesselService {

    VesselResponse createVessel(VesselRequest request);
    VesselResponse updateVessel(String id, VesselRequest request);
    void deleteVessel(String id);
    VesselResponse getVesselById(String id);
    Page<VesselResponse> getAllVessels(Pageable pageable);
}