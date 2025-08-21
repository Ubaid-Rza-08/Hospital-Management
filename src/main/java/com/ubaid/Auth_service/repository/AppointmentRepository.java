package com.ubaid.Auth_service.repository;

import com.ubaid.Auth_service.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment,Long> {
}
