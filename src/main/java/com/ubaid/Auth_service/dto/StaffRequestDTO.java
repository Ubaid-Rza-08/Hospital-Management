package com.ubaid.Auth_service.dto;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StaffRequestDTO {

    private String staffId;

    private String firstName;

    private String lastName;

    private String email;

    private String phoneNumber;

    private String role;

    private Long departmentId;

    private LocalDate hireDate;

    private BigDecimal salary;

    private boolean isActive;

    private String streetAddress;

    private String city;

    private String state;

    private String postalCode;

    private String country;
}
