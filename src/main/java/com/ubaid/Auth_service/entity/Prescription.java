package com.ubaid.Auth_service.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "prescriptions")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String prescriptionId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medical_record_id", nullable = false)
    @ToString.Exclude
    private MedicalRecord medicalRecord;

    private String medicationName;

    private String dosage;

    private String frequency;

    private String duration;

    private String instructions;

    private String status;

    private LocalDate prescribedDate;
}
