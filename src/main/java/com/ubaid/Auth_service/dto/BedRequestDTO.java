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
public class BedRequestDTO {

    private String bedNumber;

    private Long roomId;

    private String status;

    private Long patientId;

    private Timestamp admissionDate;

    private Timestamp dischargeDate;
}
