package com.gws.project_crew_management.service.impl;

import com.gws.project_crew_management.dto.request.CalendarEventRequest;
import com.gws.project_crew_management.dto.response.CalendarResponse;
import com.gws.project_crew_management.entity.CalendarEvent;
import com.gws.project_crew_management.exception.ResourceNotFoundException;
import com.gws.project_crew_management.mapper.CalendarMapper;
import com.gws.project_crew_management.repository.CalendarEventRepository;
import com.gws.project_crew_management.service.CalendarService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class CalendarServiceImpl implements CalendarService {

    private final CalendarEventRepository calendarEventRepository;
    private final CalendarMapper calendarMapper;

    @Override
    public Page<CalendarResponse> getCalendarEvents(LocalDate startDate, LocalDate endDate, String eventType, Pageable pageable) {
        Page<CalendarEvent> events;

        if (startDate != null && endDate != null) {
            events = calendarEventRepository.findByEventDateBetween(startDate, endDate, pageable);
        } else if (eventType != null && !eventType.isEmpty()) {
            events = calendarEventRepository.findByEventType(eventType, pageable);
        } else {
            events = calendarEventRepository.findAll(pageable);
        }

        return events.map(calendarMapper::toResponse);
    }

    @Override
    public List<CalendarResponse> getEventsByDate(LocalDate date) {
        return calendarEventRepository.findByEventDate(date).stream()
                .map(calendarMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CalendarResponse getEventById(String id) {
        CalendarEvent event = calendarEventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Calendar event not found with ID: " + id));
        return calendarMapper.toResponse(event);
    }

    @Override
    @Transactional
    public CalendarResponse createEvent(CalendarEventRequest request) {
        CalendarEvent event = calendarMapper.toEntity(request);
        event.setCreatedAt(LocalDateTime.now());
        event.setUpdatedAt(LocalDateTime.now());

        CalendarEvent savedEvent = calendarEventRepository.save(event);
        log.info("Calendar event created successfully with ID: {}", savedEvent.getId());
        return calendarMapper.toResponse(savedEvent);
    }

    @Override
    @Transactional
    public CalendarResponse updateEvent(String id, CalendarEventRequest request) {
        CalendarEvent existing = calendarEventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Calendar event not found with ID: " + id));

        calendarMapper.updateEntity(request, existing);
        existing.setUpdatedAt(LocalDateTime.now());

        CalendarEvent updated = calendarEventRepository.save(existing);
        log.info("Calendar event updated successfully with ID: {}", updated.getId());
        return calendarMapper.toResponse(updated);
    }

    @Override
    @Transactional
    public void deleteEvent(String id) {
        calendarEventRepository.deleteById(id);
        log.info("Calendar event deleted successfully with ID: {}", id);
    }

    @Override
    public List<CalendarResponse> getUpcomingEvents(int days) {
        LocalDate today = LocalDate.now();
        LocalDate futureDate = today.plusDays(days);
        return calendarEventRepository.findByEventDateBetween(today, futureDate, Pageable.unpaged())
                .stream()
                .map(calendarMapper::toResponse)
                .collect(Collectors.toList());
    }
}