package com.gws.project_crew_management.mapper;

import com.gws.project_crew_management.dto.request.FamilyRequest;
import com.gws.project_crew_management.dto.response.FamilyResponse;
import com.gws.project_crew_management.entity.Family;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface FamilyMapper {

    @Mapping(target = "crew", ignore = true)
    Family toEntity(FamilyRequest request);

    @Mapping(target = "crewId", source = "crew.id")
    @Mapping(target = "crewName", source = "crew.fullName")
    FamilyResponse toResponse(Family family);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "crew", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(FamilyRequest request, @MappingTarget Family family);
}