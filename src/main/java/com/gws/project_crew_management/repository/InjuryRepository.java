package com.gws.project_crew_management.repository;

import com.gws.project_crew_management.entity.Injury;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface InjuryRepository extends JpaRepository<Injury, String> {
    Page<Injury> findByCrewId(String crewId, Pageable pageable);
    Page<Injury> findByIsWorkRelated(boolean isWorkRelated, Pageable pageable);

    @Query("SELECT i FROM Injury i WHERE " +
            "LOWER(i.injuryType) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(i.injuryDetails) LIKE LOWER(CONCAT('%', :search, '%'))")
    Page<Injury> searchInjuries(@Param("search") String search, Pageable pageable);
}