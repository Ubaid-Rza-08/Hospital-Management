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
public class AppointmentRequestDTO {

    private String appointmentId;

    private Long patientId;

    private Long doctorId;

    private Long departmentId;

    private LocalDate appointmentDate;

    private LocalTime appointmentTime;

    private String status;

    private String type;

    private String reasonForVisit;

    private String notes;

    private Integer estimatedDuration;
}