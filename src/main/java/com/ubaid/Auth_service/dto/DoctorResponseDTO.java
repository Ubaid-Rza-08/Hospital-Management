package com.ubaid.Auth_service.dto;
import com.ubaid.Auth_service.entity.type.RoleType;
import lombok.*;

import java.math.BigDecimal;
import java.security.Timestamp;
import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DoctorResponseDTO {

    private Long id;

    private String username; // from User

    private Set<RoleType> roles; // from User

    private String doctorId;

    private String firstName;

    private String lastName;

    private String phoneNumber;

    private String licenseNumber;

    private String specialization;

    private String qualification;

    private Integer experienceYears;

    private BigDecimal consultationFee;

    private boolean isAvailable;

    private Set<Long> departmentIds; // or Set<DepartmentResponseDTO>

    private boolean isActive;

    private Timestamp createdAt;

    private Timestamp updatedAt;
}
