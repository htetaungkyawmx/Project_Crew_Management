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
@Table(name = "accidents")
public class Accident {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne
    @JoinColumn(name = "crew_id", nullable = false)
    private Crew crew;

    @Column(name = "vessel_name")
    private String vesselName;

    @Column(name = "chinese_vessel_name")
    private String chineseVesselName;

    @Column(name = "accident_date")
    private LocalDate accidentDate;

    @Column(name = "accident_type")
    private String accidentType;

    @Column(name = "accident_result")
    private String accidentResult;

    @Column(name = "accident_cost")
    private BigDecimal accidentCost;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "location")
    private String location;

    @Column(name = "status")
    private String status;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}