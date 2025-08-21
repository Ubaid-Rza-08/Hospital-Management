package com.ubaid.Auth_service.repository;

import com.ubaid.Auth_service.entity.MedicalRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicalRecordRepository extends JpaRepository<MedicalRecord,Long> {
}
