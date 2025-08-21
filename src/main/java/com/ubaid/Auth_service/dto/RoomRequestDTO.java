package com.ubaid.Auth_service.dto;
import lombok.*;

import java.math.BigDecimal;
import java.security.Timestamp;
import java.time.LocalDate;
import java.time.LocalTime;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RoomRequestDTO {

    private String roomNumber;

    private String type;

    private Long departmentId;

    private Integer capacity;

    private boolean isAvailable;

    private Integer floorNumber;

    private String amenities;

    private BigDecimal dailyRate;
}
