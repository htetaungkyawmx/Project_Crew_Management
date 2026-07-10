package com.gws.project_crew_management.repository;

import com.gws.project_crew_management.entity.Certificate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface CertificateRepository extends JpaRepository<Certificate, String> {

    Page<Certificate> findByCrewId(String crewId, Pageable pageable);
    Page<Certificate> findByCertificateType(String certificateType, Pageable pageable);
    Page<Certificate> findByExpiryDateBetween(LocalDate start, LocalDate end, Pageable pageable);
    Page<Certificate> findByExpiryDateBefore(LocalDate date, Pageable pageable);
    long countByExpiryDateBefore(LocalDate date);
    long countByExpiryDateBetween(LocalDate start, LocalDate end);

    @Query("SELECT c FROM Certificate c WHERE " +
            "LOWER(c.certificateName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(c.licenseNumber) LIKE LOWER(CONCAT('%', :search, '%'))")
    Page<Certificate> searchCertificates(@Param("search") String search, Pageable pageable);

    @Query("SELECT c.certificateName, c.createdAt FROM Certificate c ORDER BY c.createdAt DESC")
    List<Object[]> findRecentCertificates();
}