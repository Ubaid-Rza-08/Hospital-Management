package com.ubaid.Auth_service.repository;

import com.ubaid.Auth_service.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment,Long> {
}
