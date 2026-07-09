package com.gws.project_crew_management.repository;

import com.gws.project_crew_management.entity.Payment;
import com.gws.project_crew_management.enums.PaymentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, String> {
    Page<Payment> findByCrewId(String crewId, Pageable pageable);
    Page<Payment> findByStatus(String status, Pageable pageable);
    long countByStatus(PaymentStatus status);

    @Query("SELECT SUM(p.paymentAmount) FROM Payment p")
    BigDecimal sumAllAmounts();

    @Query("SELECT p FROM Payment p WHERE " +
            "LOWER(p.transactionId) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(p.paymentType) LIKE LOWER(CONCAT('%', :search, '%'))")
    Page<Payment> searchPayments(@Param("search") String search, Pageable pageable);
}