package com.gws.project_crew_management.dto.request;

import com.gws.project_crew_management.enums.Rank;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CrewRequest {

    @NotBlank(message = "Seaman code is required")
    private String seamanCode;

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;

    private String placeOfBirth;
    private String nationality;
    private String email;
    private String phoneNumber;
    private String emergencyContact;

    @NotNull(message = "Rank is required")
    private Rank rank;

    private String licenseNumber;
    private LocalDate licenseExpiryDate;
    private String maritalStatus;
    private String bloodType;
    private Double height;
    private Double weight;
    private String address;
    private String currentVesselId;
    private String currentContractId;
    private List<String> skills;
    private List<String> languages;
}