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
public class InvoiceRequestDTO {

    private String invoiceNumber;

    private Long patientId;

    private Long appointmentId;

    private BigDecimal totalAmount;

    private BigDecimal taxAmount;

    private BigDecimal discountAmount;

    private BigDecimal netAmount;

    private String status;

    private LocalDate invoiceDate;

    private LocalDate dueDate;

    // Optional: list of InvoiceItemRequestDTO if creating with items
    private Set<InvoiceItemRequestDTO> invoiceItems;
}
