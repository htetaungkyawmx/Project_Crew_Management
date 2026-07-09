package com.gws.project_crew_management.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "vessels")
public class Vessel {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "vessel_name", nullable = false)
    private String vesselName;

    @Column(name = "imo_number", unique = true)
    private String imoNumber;

    @Column(name = "call_sign")
    private String callSign;

    @Column(name = "flag_state")
    private String flagState;

    @Column(name = "port_of_registry")
    private String portOfRegistry;

    @Column(name = "gross_tonnage")
    private Double grossTonnage;

    @Column(name = "net_tonnage")
    private Double netTonnage;

    @Column(name = "dead_weight")
    private Double deadWeight;

    @Column(name = "length")
    private Double length;

    @Column(name = "breadth")
    private Double breadth;

    @Column(name = "depth")
    private Double depth;

    @Column(name = "year_built")
    private Integer yearBuilt;

    @Column(name = "shipyard")
    private String shipyard;

    @Column(name = "owner")
    private String owner;

    @Column(name = "manager")
    private String manager;

    @Column(name = "is_active")
    private boolean isActive = true;

    @OneToMany(mappedBy = "vessel", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Contract> contracts;

    @OneToMany(mappedBy = "currentVessel", fetch = FetchType.LAZY)
    private List<Crew> crewOnboard;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}