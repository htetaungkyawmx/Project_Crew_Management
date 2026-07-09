package com.gws.project_crew_management.repository;

import com.gws.project_crew_management.entity.Qualification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface QualificationRepository extends JpaRepository<Qualification, String> {
    Page<Qualification> findByCrewId(String crewId, Pageable pageable);

    @Query("SELECT q FROM Qualification q WHERE " +
            "LOWER(q.qualificationName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(q.institution) LIKE LOWER(CONCAT('%', :search, '%'))")
    Page<Qualification> searchQualifications(@Param("search") String search, Pageable pageable);
}