package com.gws.project_crew_management.repository;

import com.gws.project_crew_management.entity.Family;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface FamilyRepository extends JpaRepository<Family, String> {
    Page<Family> findByCrewId(String crewId, Pageable pageable);

    @Query("SELECT f FROM Family f WHERE " +
            "LOWER(f.fullName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(f.relation) LIKE LOWER(CONCAT('%', :search, '%'))")
    Page<Family> searchFamilyMembers(@Param("search") String search, Pageable pageable);
}