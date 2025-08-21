package com.ubaid.Auth_service.dto;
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
public class LabTestResponseDTO {

    private Long id;

    private String testId;

    private Long medicalRecordId; // or MedicalRecordResponseDTO

    private String testName;

    private String testType;

    private String status;

    private LocalDate orderedDate;

    private LocalDate completedDate;

    private String results;

    private String normalRange;

    private Long labTechnicianId; // or StaffResponseDTO
}
