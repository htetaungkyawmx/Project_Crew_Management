package com.gws.project_crew_management.mapper;

import com.gws.project_crew_management.dto.request.CalendarEventRequest;
import com.gws.project_crew_management.dto.response.CalendarResponse;
import com.gws.project_crew_management.entity.CalendarEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CalendarMapper {

    CalendarEvent toEntity(CalendarEventRequest request);

    CalendarResponse toResponse(CalendarEvent event);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(CalendarEventRequest request, @MappingTarget CalendarEvent event);
}