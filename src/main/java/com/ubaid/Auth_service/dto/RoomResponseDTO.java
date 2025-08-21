package com.ubaid.Auth_service.dto;
import lombok.*;

import java.math.BigDecimal;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RoomResponseDTO {

    private Long id;

    private String roomNumber;

    private String type;

    private Long departmentId; // or DepartmentResponseDTO

    private Integer capacity;

    private boolean isAvailable;

    private Integer floorNumber;

    private String amenities;

    private BigDecimal dailyRate;

    // Optional: list of bed IDs if needed
    private Set<Long> bedIds;
}
