package com.gws.project_crew_management.mapper;

import com.gws.project_crew_management.dto.request.PaymentRequest;
import com.gws.project_crew_management.dto.response.PaymentResponse;
import com.gws.project_crew_management.entity.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PaymentMapper {

    @Mapping(target = "crew", ignore = true)
    @Mapping(target = "contract", ignore = true)
    Payment toEntity(PaymentRequest request);

    @Mapping(target = "crewId", source = "crew.id")
    @Mapping(target = "crewName", source = "crew.fullName")
    @Mapping(target = "contractId", source = "contract.id")
    @Mapping(target = "contractNumber", source = "contract.contractNumber")
    PaymentResponse toResponse(Payment payment);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "crew", ignore = true)
    @Mapping(target = "contract", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(PaymentRequest request, @MappingTarget Payment payment);
}