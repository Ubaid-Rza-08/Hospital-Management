package com.ubaid.Auth_service.entity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "staff")
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String staffId;

    private String firstName;

    private String lastName;

    @Column(unique = true)
    private String email;

    private String phoneNumber;

    private String role;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id", nullable = false)
    @ToString.Exclude
    private Department department;

    private LocalDate hireDate;

    private BigDecimal salary;

    private boolean isActive;

    private String streetAddress;

    private String city;

    private String state;

    private String postalCode;

    private String country;

    @OneToMany(mappedBy = "labTechnician", cascade = {CascadeType.ALL}, orphanRemoval = true)
    @ToString.Exclude
    private Set<LabTest> labTests = new HashSet<>();
}