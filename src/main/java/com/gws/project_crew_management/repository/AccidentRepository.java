package com.gws.project_crew_management.repository;

import com.gws.project_crew_management.entity.Accident;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AccidentRepository extends JpaRepository<Accident, String> {
    Page<Accident> findByCrewId(String crewId, Pageable pageable);
    Page<Accident> findByAccidentType(String accidentType, Pageable pageable);

    @Query("SELECT a FROM Accident a WHERE " +
            "LOWER(a.vesselName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(a.accidentType) LIKE LOWER(CONCAT('%', :search, '%'))")
    Page<Accident> searchAccidents(@Param("search") String search, Pageable pageable);
}