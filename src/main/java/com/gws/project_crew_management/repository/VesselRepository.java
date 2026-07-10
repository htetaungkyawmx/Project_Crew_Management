package com.gws.project_crew_management.repository;

import com.gws.project_crew_management.entity.Vessel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VesselRepository extends JpaRepository<Vessel, String> {
    Optional<Vessel> findByImoNumber(String imoNumber);
    Page<Vessel> findByIsActive(boolean isActive, Pageable pageable);
    long countByIsActive(boolean isActive);

    @Query("SELECT v FROM Vessel v WHERE " +
            "LOWER(v.vesselName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(v.imoNumber) LIKE LOWER(CONCAT('%', :search, '%'))")
    Page<Vessel> searchVessels(@Param("search") String search, Pageable pageable);
}