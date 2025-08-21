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
public class PaymentRequestDTO {

    private String paymentId;

    private Long appointmentId;

    private Long patientId;

    private BigDecimal amount;

    private String status;

    private String method;

    private String transactionId;

    private Timestamp paymentDate;

    private String description;

    private BigDecimal insuranceCoveredAmount;

    private BigDecimal patientPaidAmount;
}
