package com.gws.project_crew_management.mapper;

import com.gws.project_crew_management.dto.request.AccidentRequest;
import com.gws.project_crew_management.dto.response.AccidentResponse;
import com.gws.project_crew_management.entity.Accident;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface AccidentMapper {

    @Mapping(target = "crew", ignore = true)
    Accident toEntity(AccidentRequest request);

    @Mapping(target = "crewId", source = "crew.id")
    @Mapping(target = "crewName", source = "crew.fullName")
    AccidentResponse toResponse(Accident accident);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "crew", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(AccidentRequest request, @MappingTarget Accident accident);
}