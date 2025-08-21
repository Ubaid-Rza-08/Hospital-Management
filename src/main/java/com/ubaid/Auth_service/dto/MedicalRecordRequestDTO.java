package com.ubaid.Auth_service.dto;
import lombok.*;

import java.time.LocalDate;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MedicalRecordRequestDTO {

    private String recordId;

    private Long patientId;

    private Long doctorId;

    private Long appointmentId;

    private LocalDate visitDate;

    private String diagnosis;

    private String symptoms;

    private String treatmentPlan;

    private String notes;

    private boolean followUpRequired;

    private LocalDate followUpDate;
}
