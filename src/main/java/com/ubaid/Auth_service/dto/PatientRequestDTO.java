package com.ubaid.Auth_service.dto;

import com.ubaid.Auth_service.entity.type.BloodGroupType;
import lombok.Data;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PatientRequestDTO {

    private String patientId;

    private String firstName;

    private String lastName;

    private String phoneNumber;

    private LocalDate dateOfBirth;

    private String gender;

    private String bloodGroup;

    private String emergencyContact;

    private String emergencyContactRelation;

    private String streetAddress;

    private String city;

    private String state;

    private String postalCode;

    private String country;

    private boolean isActive;
}
