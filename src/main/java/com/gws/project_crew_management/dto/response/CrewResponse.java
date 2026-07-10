package com.gws.project_crew_management.dto.response;

import com.gws.project_crew_management.enums.Rank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CrewResponse {
    private String id;
    private String seamanCode;
    private String firstName;
    private String lastName;
    private String fullName;
    private LocalDate dateOfBirth;
    private String placeOfBirth;
    private String nationality;
    private String email;
    private String phoneNumber;
    private String emergencyContact;
    private String rank;
    private String licenseNumber;
    private LocalDate licenseExpiryDate;
    private String maritalStatus;
    private String bloodType;
    private Double height;
    private Double weight;
    private String address;
    private String profileImageUrl;
    private boolean isActive;
    private VesselResponse currentVessel;
    private ContractResponse currentContract;
    private List<String> skills;
    private List<String> languages;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}