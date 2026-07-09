package com.gws.project_crew_management.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CalendarResponse {
    private String id;
    private LocalDate eventDate;
    private String title;
    private String description;
    private String eventType;
    private String startTime;
    private String endTime;
    private String location;
    private boolean isAllDay;
    private List<String> participants;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}