package com.ubaid.Auth_service.dto;
import lombok.*;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SpecializationResponseDTO {

    private Long id;

    private String specializationName;

    private String specializationCode;

    private String description;

    private Long departmentId; // or DepartmentResponseDTO
}