package com.gws.project_crew_management.repository;

import com.gws.project_crew_management.entity.Crew;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CrewRepository extends JpaRepository<Crew, String> {
    Optional<Crew> findBySeamanCode(String seamanCode);
    boolean existsBySeamanCode(String seamanCode);

    Page<Crew> findByCrewRank(String crewRank, Pageable pageable);

    Page<Crew> findByCurrentVesselId(String vesselId, Pageable pageable);
    Page<Crew> findByIsActive(boolean isActive, Pageable pageable);
    long countByIsActive(boolean isActive);

    @Query("SELECT c FROM Crew c WHERE " +
            "LOWER(c.fullName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(c.seamanCode) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(c.email) LIKE LOWER(CONCAT('%', :search, '%'))")
    Page<Crew> searchCrews(@Param("search") String search, Pageable pageable);

    @Query("SELECT c.fullName, c.createdAt FROM Crew c ORDER BY c.createdAt DESC")
    List<Object[]> findRecentCrews();
}