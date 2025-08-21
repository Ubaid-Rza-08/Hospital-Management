package com.ubaid.Auth_service.dto;
import lombok.*;

import java.math.BigDecimal;
import java.security.Timestamp;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BedResponseDTO {

    private Long id;

    private String bedNumber;

    private Long roomId; // or RoomResponseDTO

    private String status;

    private Long patientId; // or PatientResponseDTO

    private Timestamp admissionDate;

    private Timestamp dischargeDate;
}
