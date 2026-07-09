package com.gws.project_crew_management.controller;

import com.gws.project_crew_management.dto.request.CalendarEventRequest;
import com.gws.project_crew_management.dto.response.CalendarResponse;
import com.gws.project_crew_management.service.CalendarService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/calendar")
@RequiredArgsConstructor
public class CalendarController {

    private final CalendarService calendarService;

    @GetMapping
    public ResponseEntity<Page<CalendarResponse>> getCalendarEvents(
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate,
            @RequestParam(required = false) String eventType,
            Pageable pageable) {
        return ResponseEntity.ok(calendarService.getCalendarEvents(startDate, endDate, eventType, pageable));
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<List<CalendarResponse>> getEventsByDate(@PathVariable LocalDate date) {
        return ResponseEntity.ok(calendarService.getEventsByDate(date));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CalendarResponse> getEventById(@PathVariable String id) {
        return ResponseEntity.ok(calendarService.getEventById(id));
    }

    @PostMapping
    public ResponseEntity<CalendarResponse> createEvent(@Valid @RequestBody CalendarEventRequest eventRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(calendarService.createEvent(eventRequest));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CalendarResponse> updateEvent(@PathVariable String id, @Valid @RequestBody CalendarEventRequest eventRequest) {
        return ResponseEntity.ok(calendarService.updateEvent(id, eventRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable String id) {
        calendarService.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/upcoming")
    public ResponseEntity<List<CalendarResponse>> getUpcomingEvents(
            @RequestParam(defaultValue = "7") int days) {
        return ResponseEntity.ok(calendarService.getUpcomingEvents(days));
    }
}