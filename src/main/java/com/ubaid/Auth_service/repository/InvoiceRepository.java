package com.ubaid.Auth_service.repository;

import com.ubaid.Auth_service.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepository extends JpaRepository<Invoice,Long> {
}
