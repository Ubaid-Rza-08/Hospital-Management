package com.ubaid.Auth_service.repository;

import com.ubaid.Auth_service.entity.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrescriptionRepository extends JpaRepository<Prescription,Long> {
}
