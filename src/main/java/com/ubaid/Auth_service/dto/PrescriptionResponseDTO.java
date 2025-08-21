package com.ubaid.Auth_service.dto;
import lombok.*;

import java.security.Timestamp;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Set;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PrescriptionResponseDTO {

    private Long id;

    private String prescriptionId;

    private Long medicalRecordId; // or MedicalRecordResponseDTO

    private String medicationName;

    private String dosage;

    private String frequency;

    private String duration;

    private String instructions;

    private String status;

    private LocalDate prescribedDate;
}
