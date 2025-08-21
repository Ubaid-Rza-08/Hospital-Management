package com.ubaid.Auth_service.dto;
import lombok.*;

import java.security.Timestamp;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Set;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ScheduleRequestDTO {

    private Long doctorId;

    private String dayOfWeek;

    private LocalTime startTime;

    private LocalTime endTime;

    private boolean isAvailable;

    private Integer slotDuration;
}