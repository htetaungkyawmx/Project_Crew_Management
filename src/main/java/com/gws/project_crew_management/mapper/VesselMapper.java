package com.gws.project_crew_management.mapper;

import com.gws.project_crew_management.dto.request.VesselRequest;
import com.gws.project_crew_management.dto.response.VesselResponse;
import com.gws.project_crew_management.entity.Vessel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface VesselMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
//    @Mapping(target = "isActive", ignore = true)
    @Mapping(target = "contracts", ignore = true)
    @Mapping(target = "crewOnboard", ignore = true)
    Vessel toEntity(VesselRequest request);

    VesselResponse toResponse(Vessel vessel);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
//    @Mapping(target = "isActive", ignore = true)
    @Mapping(target = "contracts", ignore = true)
    @Mapping(target = "crewOnboard", ignore = true)
    void updateEntity(VesselRequest request, @MappingTarget Vessel vessel);
}