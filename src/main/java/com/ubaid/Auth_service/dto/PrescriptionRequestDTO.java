package com.ubaid.Auth_service.dto;
import lombok.*;

import java.security.Timestamp;
import java.time.LocalDate;
import java.time.LocalTime;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PrescriptionRequestDTO {

    private String prescriptionId;

    private Long medicalRecordId;

    private String medicationName;

    private String dosage;

    private String frequency;

    private String duration;

    private String instructions;

    private String status;

    private LocalDate prescribedDate;
}
