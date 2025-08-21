package com.ubaid.Auth_service.dto;
import lombok.*;

import java.math.BigDecimal;
import java.security.Timestamp;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PaymentResponseDTO {

    private Long id;

    private String paymentId;

    private Long appointmentId; // or AppointmentResponseDTO

    private Long patientId; // or PatientResponseDTO

    private BigDecimal amount;

    private String status;

    private String method;

    private String transactionId;

    private Timestamp paymentDate;

    private String description;

    private BigDecimal insuranceCoveredAmount;

    private BigDecimal patientPaidAmount;

    private Timestamp createdAt;
}
