package com.gws.project_crew_management.mapper;

import com.gws.project_crew_management.dto.request.ContractRequest;
import com.gws.project_crew_management.dto.response.ContractResponse;
import com.gws.project_crew_management.entity.Contract;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Mapper(componentModel = "spring")
public interface ContractMapper {

    @Mapping(target = "crew", ignore = true)
    @Mapping(target = "vessel", ignore = true)
    Contract toEntity(ContractRequest request);

    @Mapping(target = "crewId", source = "crew.id")
    @Mapping(target = "crewName", source = "crew.fullName")
    @Mapping(target = "vesselId", source = "vessel.id")
    @Mapping(target = "vesselName", source = "vessel.vesselName")
    @Mapping(target = "daysRemaining", expression = "java(calculateDaysRemaining(contract.getEndDate()))")
    ContractResponse toResponse(Contract contract);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "crew", ignore = true)
    @Mapping(target = "vessel", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(ContractRequest request, @MappingTarget Contract contract);

    default Long calculateDaysRemaining(LocalDate endDate) {
        if (endDate == null) return null;
        return ChronoUnit.DAYS.between(LocalDate.now(), endDate);
    }
}