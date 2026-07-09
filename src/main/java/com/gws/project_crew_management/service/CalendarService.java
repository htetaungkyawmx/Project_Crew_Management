package com.gws.project_crew_management.service;

import com.gws.project_crew_management.dto.request.CalendarEventRequest;
import com.gws.project_crew_management.dto.response.CalendarResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

public interface CalendarService {
    Page<CalendarResponse> getCalendarEvents(LocalDate startDate, LocalDate endDate, String eventType, Pageable pageable);
    List<CalendarResponse> getEventsByDate(LocalDate date);
    CalendarResponse getEventById(String id);
    CalendarResponse createEvent(CalendarEventRequest request);
    CalendarResponse updateEvent(String id, CalendarEventRequest request);
    void deleteEvent(String id);
    List<CalendarResponse> getUpcomingEvents(int days);
}