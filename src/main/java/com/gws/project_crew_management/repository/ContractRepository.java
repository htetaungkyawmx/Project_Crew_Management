package com.gws.project_crew_management.repository;

import com.gws.project_crew_management.entity.Contract;
import com.gws.project_crew_management.enums.ContractStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ContractRepository extends JpaRepository<Contract, String> {
    Page<Contract> findByCrewId(String crewId, Pageable pageable);
    Page<Contract> findByVesselId(String vesselId, Pageable pageable);
    Page<Contract> findByStatus(String status, Pageable pageable);
    Page<Contract> findByIsActive(boolean isActive, Pageable pageable);
    Page<Contract> findByEndDateBetween(LocalDate start, LocalDate end, Pageable pageable);

    Optional<Contract> findByCrewIdAndStatus(String crewId, ContractStatus status);

    @Query("SELECT CASE WHEN COUNT(c) > 0 THEN true ELSE false END FROM Contract c WHERE c.crew.id = :crewId AND c.status = :status")
    boolean existsByCrewIdAndStatus(@Param("crewId") String crewId, @Param("status") String status);

    @Query("SELECT COUNT(c) FROM Contract c WHERE c.status = :status")
    long countByStatus(@Param("status") String status);

    long countByEndDateBetween(LocalDate start, LocalDate end);

    @Query("SELECT c FROM Contract c WHERE " +
            "LOWER(c.contractNumber) LIKE LOWER(CONCAT('%', :search, '%'))")
    Page<Contract> searchContracts(@Param("search") String search, Pageable pageable);

    @Query("SELECT c.contractNumber, c.createdAt FROM Contract c ORDER BY c.createdAt DESC")
    List<Object[]> findRecentContracts();

    @Query("SELECT e.eventDate, e.title, e.description, e.eventType FROM CalendarEvent e WHERE e.eventDate BETWEEN :startDate AND :endDate ORDER BY e.eventDate ASC")
    List<Object[]> findUpcomingEvents(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
}