package com.gws.project_crew_management.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "injuries")
public class Injury {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne
    @JoinColumn(name = "crew_id", nullable = false)
    private Crew crew;

    @Column(name = "illness")
    private String illness;

    @Column(name = "medical_name")
    private String medicalName;

    @Column(name = "hospital")
    private String hospital;

    @Column(name = "treatment_start_date")
    private LocalDate treatmentStartDate;

    @Column(name = "recovery_date")
    private LocalDate recoveryDate;

    @Column(name = "public_private")
    private String publicPrivate;

    @Column(name = "expense_won", precision = 15, scale = 2)
    private BigDecimal expenseWon;

    @Column(name = "expense_ex", precision = 15, scale = 2)
    private BigDecimal expenseEx;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;

    @Column(name = "injury_type")
    private String injuryType;

    @Column(name = "injury_details", columnDefinition = "TEXT")
    private String injuryDetails;

    @Column(name = "body_part_affected")
    private String bodyPartAffected;

    @Column(name = "severity")
    private String severity;

    @Column(name = "treatment_received", columnDefinition = "TEXT")
    private String treatmentReceived;

    @Column(name = "doctor_name")
    private String doctorName;

    @Column(name = "is_work_related")
    private boolean isWorkRelated;

    @Column(name = "reporting_date")
    private LocalDate reportingDate;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}