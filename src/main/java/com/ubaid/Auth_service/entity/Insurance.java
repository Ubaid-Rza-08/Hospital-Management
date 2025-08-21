package com.ubaid.Auth_service.entity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "insurances")
public class Insurance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String insuranceId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    @ToString.Exclude
    private Patient patient;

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