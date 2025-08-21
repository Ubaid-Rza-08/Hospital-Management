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
public class InvoiceResponseDTO {

    private Long id;

    private String invoiceNumber;

    private Long patientId; // or PatientResponseDTO

    private Long appointmentId; // or AppointmentResponseDTO

    private BigDecimal totalAmount;

    private BigDecimal taxAmount;

    private BigDecimal discountAmount;

    private BigDecimal netAmount;

    private String status;

    private LocalDate invoiceDate;

    private LocalDate dueDate;

    private Timestamp createdAt;

    // Optional: list of items
    private Set<InvoiceItemResponseDTO> invoiceItems;
}
