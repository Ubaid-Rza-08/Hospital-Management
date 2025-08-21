package com.ubaid.Auth_service.dto;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InsuranceResponseDTO {

    private Long id;

    private String insuranceId;

    private Long patientId; // or PatientResponseDTO

    private String providerName;

    private String policyNumber;

    private String groupNumber;

    private String type;

    private BigDecimal coverageAmount;

    private BigDecimal deductibleAmount;

    private BigDecimal copayAmount;

    private LocalDate startDate;

    private LocalDate endDate;

    private boolean isPrimary;

    private boolean isActive;
}
