package com.gws.project_crew_management.mapper;

import com.gws.project_crew_management.dto.request.CertificateRequest;
import com.gws.project_crew_management.dto.response.CertificateResponse;
import com.gws.project_crew_management.entity.Certificate;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Mapper(componentModel = "spring")
public interface CertificateMapper {

    @Mapping(target = "crew", ignore = true)
    Certificate toEntity(CertificateRequest request);

    @Mapping(target = "crewId", source = "crew.id")
    @Mapping(target = "crewName", source = "crew.fullName")
    @Mapping(target = "daysRemaining", expression = "java(calculateDaysRemaining(certificate.getExpiryDate()))")
    @Mapping(target = "status", expression = "java(determineStatus(certificate.getExpiryDate()))")
    @Mapping(target = "expirationStatus", expression = "java(determineExpirationStatus(certificate.getExpiryDate()))")
    CertificateResponse toResponse(Certificate certificate);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "crew", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "fileUrl", ignore = true)
    void updateEntity(CertificateRequest request, @MappingTarget Certificate certificate);

    @Named("calculateDaysRemaining")
    default Long calculateDaysRemaining(LocalDate expiryDate) {
        if (expiryDate == null) return null;
        return ChronoUnit.DAYS.between(LocalDate.now(), expiryDate);
    }

    @Named("determineStatus")
    default String determineStatus(LocalDate expiryDate) {
        if (expiryDate == null) return "N/A";
        long days = ChronoUnit.DAYS.between(LocalDate.now(), expiryDate);
        if (days < 0) return "Expired";
        if (days <= 30) return "Expiring Soon";
        return "Valid";
    }

    @Named("determineExpirationStatus")
    default String determineExpirationStatus(LocalDate expiryDate) {
        if (expiryDate == null) return "None";
        long days = ChronoUnit.DAYS.between(LocalDate.now(), expiryDate);
        if (days < -30) return "Date Limit";
        if (days < 0) return "Expired";
        if (days <= 30) return "Date Limit";
        return "Valid";
    }
}