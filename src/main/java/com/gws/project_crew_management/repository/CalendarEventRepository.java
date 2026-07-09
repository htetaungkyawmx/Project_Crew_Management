package com.gws.project_crew_management.repository;

import com.gws.project_crew_management.entity.CalendarEvent;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface CalendarEventRepository extends JpaRepository<CalendarEvent, String> {
    List<CalendarEvent> findByEventDate(LocalDate date);
    Page<CalendarEvent> findByEventDateBetween(LocalDate start, LocalDate end, Pageable pageable);
    Page<CalendarEvent> findByEventType(String eventType, Pageable pageable);
    List<CalendarEvent> findByEventDateBetween(LocalDate start, LocalDate end);
}