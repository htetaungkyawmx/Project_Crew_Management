package com.gws.project_crew_management.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CalendarEventRequest {

    @NotNull(message = "Event date is required")
    private LocalDate eventDate;

    private String title;
    private String description;
    private String eventType;
    private String startTime;
    private String endTime;
    private String location;
    private boolean isAllDay;
    private List<String> participants;
}