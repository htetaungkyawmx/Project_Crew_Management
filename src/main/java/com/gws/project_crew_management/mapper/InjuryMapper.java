package com.gws.project_crew_management.mapper;

import com.gws.project_crew_management.dto.request.InjuryRequest;
import com.gws.project_crew_management.dto.response.InjuryResponse;
import com.gws.project_crew_management.entity.Injury;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

import java.time.LocalDate;

@Mapper(componentModel = "spring")
public interface InjuryMapper {

    @Mapping(target = "crew", ignore = true)
    Injury toEntity(InjuryRequest request);

    @Mapping(target = "crewId", source = "crew.id")
    @Mapping(target = "crewName", source = "crew.fullName")
    @Mapping(target = "status", expression = "java(determineInjuryStatus(injury.getRecoveryDate()))")
    InjuryResponse toResponse(Injury injury);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "crew", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(InjuryRequest request, @MappingTarget Injury injury);

    @Named("determineInjuryStatus")
    default String determineInjuryStatus(LocalDate recoveryDate) {
        if (recoveryDate == null) return "Under Treatment";
        return recoveryDate.isBefore(LocalDate.now()) ? "Recovered" : "Under Treatment";
    }
}