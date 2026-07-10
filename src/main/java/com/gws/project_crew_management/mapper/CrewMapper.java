package com.gws.project_crew_management.mapper;

import com.gws.project_crew_management.dto.request.CrewRequest;
import com.gws.project_crew_management.dto.response.CrewResponse;
import com.gws.project_crew_management.entity.Crew;
import org.mapstruct.*;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface CrewMapper {

    Crew toEntity(CrewRequest request);

    @Mapping(target = "currentVessel", source = "currentVessel")
    @Mapping(target = "currentContract", source = "currentContract")
    @Mapping(target = "rank", source = "crewRank")
    CrewResponse toResponse(Crew crew);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "fullName", ignore = true)
    @Mapping(target = "currentVessel", ignore = true)
    @Mapping(target = "currentContract", ignore = true)
    @Mapping(target = "certificates", ignore = true)
    @Mapping(target = "contracts", ignore = true)
    @Mapping(target = "familyMembers", ignore = true)
    @Mapping(target = "injuries", ignore = true)
    @Mapping(target = "accidents", ignore = true)
    @Mapping(target = "qualifications", ignore = true)
    void updateEntity(CrewRequest request, @MappingTarget Crew crew);
}