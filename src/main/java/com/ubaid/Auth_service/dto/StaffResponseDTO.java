package com.ubaid.Auth_service.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StaffResponseDTO {

    private Long id;

    private String staffId;

    private String firstName;

    private String lastName;

    private String email;

    private String phoneNumber;

    private String role;

    private Long departmentId; // or DepartmentResponseDTO

    private LocalDate hireDate;

    private BigDecimal salary;

    private boolean isActive;

    private String streetAddress;

    private String city;

    private String state;

    private String postalCode;

    private String country;

    // Optional: list of labTest IDs if needed
    private Set<Long> labTestIds;
}
