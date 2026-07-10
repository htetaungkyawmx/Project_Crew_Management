package com.gws.project_crew_management.repository;

import com.gws.project_crew_management.entity.Injury;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface InjuryRepository extends JpaRepository<Injury, String> {
    Page<Injury> findByCrewId(String crewId, Pageable pageable);
    Page<Injury> findByIsWorkRelated(boolean isWorkRelated, Pageable pageable);

    long countByRecoveryDateIsNull();
    long countByRecoveryDateBefore(LocalDate date);
    long countByIsWorkRelated(boolean isWorkRelated);

    long countByCrewId(String crewId);
    long countByCrewIdAndRecoveryDateIsNull(String crewId);
    long countByCrewIdAndRecoveryDateBefore(String crewId, LocalDate date);
    long countByCrewIdAndIsWorkRelated(String crewId, boolean isWorkRelated);

    @Query("SELECT i FROM Injury i WHERE " +
            "LOWER(i.injuryType) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(i.injuryDetails) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(i.illness) LIKE LOWER(CONCAT('%', :search, '%'))")
    Page<Injury> searchInjuries(@Param("search") String search, Pageable pageable);
}