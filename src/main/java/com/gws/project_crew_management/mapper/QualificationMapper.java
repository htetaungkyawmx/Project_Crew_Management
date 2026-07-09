package com.gws.project_crew_management.mapper;

import com.gws.project_crew_management.dto.request.QualificationRequest;
import com.gws.project_crew_management.dto.response.QualificationResponse;
import com.gws.project_crew_management.entity.Qualification;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Mapper(componentModel = "spring")
public interface QualificationMapper {

    @Mapping(target = "crew", ignore = true)
    Qualification toEntity(QualificationRequest request);

    @Mapping(target = "crewId", source = "crew.id")
    @Mapping(target = "crewName", source = "crew.fullName")
    @Mapping(target = "daysRemaining", expression = "java(calculateDaysRemaining(qualification.getExpiryDate()))")
    @Mapping(target = "status", expression = "java(determineStatus(qualification.getExpiryDate()))")
    QualificationResponse toResponse(Qualification qualification);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "crew", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "fileUrl", ignore = true)
    void updateEntity(QualificationRequest request, @MappingTarget Qualification qualification);

    default Long calculateDaysRemaining(LocalDate expiryDate) {
        if (expiryDate == null) return null;
        return ChronoUnit.DAYS.between(LocalDate.now(), expiryDate);
    }

    default String determineStatus(LocalDate expiryDate) {
        if (expiryDate == null) return "N/A";
        long days = ChronoUnit.DAYS.between(LocalDate.now(), expiryDate);
        if (days < 0) return "Expired";
        if (days <= 30) return "Expiring Soon";
        return "Valid";
    }
}