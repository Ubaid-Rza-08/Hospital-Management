package com.ubaid.Auth_service.dto;
import lombok.*;

import java.security.Timestamp;
import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MedicalRecordResponseDTO {

    private Long id;

    private String recordId;

    private Long patientId; // or PatientResponseDTO

    private Long doctorId; // or DoctorResponseDTO

    private Long appointmentId; // or AppointmentResponseDTO

    private LocalDate visitDate;

    private String diagnosis;

    private String symptoms;

    private String treatmentPlan;

    private String notes;

    private boolean followUpRequired;

    private LocalDate followUpDate;

    private Timestamp createdAt;

    private Timestamp updatedAt;

    // Optional: lists of related IDs if needed
    private Set<Long> prescriptionIds;

    private Set<Long> labTestIds;
}
