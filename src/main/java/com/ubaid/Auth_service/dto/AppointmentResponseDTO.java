package com.ubaid.Auth_service.dto;
import lombok.*;

import java.math.BigDecimal;
import java.security.Timestamp;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Set;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AppointmentResponseDTO {

    private Long id;

    private String appointmentId;

    private Long patientId; // or PatientResponseDTO

    private Long doctorId; // or DoctorResponseDTO

    private Long departmentId; // or DepartmentResponseDTO

    private LocalDate appointmentDate;

    private LocalTime appointmentTime;

    private String status;

    private String type;

    private String reasonForVisit;

    private String notes;

    private Integer estimatedDuration;

    private Timestamp createdAt;

    private Timestamp updatedAt;

    // Optional: lists of related IDs if needed
    private Set<Long> medicalRecordIds;

    private Set<Long> paymentIds;

    private Set<Long> invoiceIds;
}
